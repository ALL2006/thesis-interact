package com.graduation.service;

import com.graduation.dao.GroupMemberDAO;
import com.graduation.dao.ProjectGroupDAO;
import com.graduation.dao.ProjectDAO;
import com.graduation.dao.SelectionDAO;
import com.graduation.model.GroupMember;
import com.graduation.model.ProjectGroup;
import com.graduation.model.Project;

import java.sql.SQLException;
import java.util.List;

/**
 * 小组协作服务层
 */
public class GroupService {

    private ProjectGroupDAO projectGroupDAO;
    private GroupMemberDAO groupMemberDAO;
    private ProjectDAO projectDAO;
    private SelectionDAO selectionDAO;

    public GroupService() {
        this.projectGroupDAO = new ProjectGroupDAO();
        this.groupMemberDAO = new GroupMemberDAO();
        this.projectDAO = new ProjectDAO();
        this.selectionDAO = new SelectionDAO();
    }

    /**
     * 获取所有可加入的小组列表（未满员的）
     * @return 小组列表
     */
    public List<ProjectGroup> getAvailableGroups() throws SQLException {
        List<ProjectGroup> allGroups = projectGroupDAO.findAll();
        // 过滤出未满员的小组
        for (int i = allGroups.size() - 1; i >= 0; i--) {
            if (allGroups.get(i).isFull()) {
                allGroups.remove(i);
            }
        }
        return allGroups;
    }

    /**
     * 获取课题的所有小组
     * @param projectId 课题ID
     * @return 小组列表
     */
    public List<ProjectGroup> getGroupsByProject(Integer projectId) throws SQLException {
        return projectGroupDAO.findByProjectId(projectId);
    }

    /**
     * 获取学生所在的所有小组
     * @param studentId 学生ID
     * @return 小组列表
     */
    public List<ProjectGroup> getGroupsByStudent(Integer studentId) throws SQLException {
        return projectGroupDAO.findByStudentId(studentId);
    }

    /**
     * 获取学生作为组长的小组
     * @param studentId 学生ID
     * @return 小组列表
     */
    public List<ProjectGroup> getLedGroups(Integer studentId) throws SQLException {
        return projectGroupDAO.findByLeaderId(studentId);
    }

    /**
     * 获取小组详情（含成员列表）
     * @param groupId 小组ID
     * @return 小组对象
     */
    public ProjectGroup getGroupDetail(Integer groupId) throws SQLException {
        ProjectGroup group = projectGroupDAO.findById(groupId);
        if (group == null) {
            throw new IllegalArgumentException("小组不存在");
        }
        return group;
    }

    /**
     * 获取小组的所有成员
     * @param groupId 小组ID
     * @return 成员列表
     */
    public List<GroupMember> getGroupMembers(Integer groupId) throws SQLException {
        return groupMemberDAO.findByGroupId(groupId);
    }

    /**
     * 创建小组
     * @param projectId 课题ID
     * @param leaderId 组长（学生）ID
     * @param groupName 小组名称
     * @param maxMembers 最大成员数
     * @param description 描述
     * @return 新小组ID
     */
    public int createGroup(Integer projectId, Integer leaderId, String groupName, Integer maxMembers, String description) throws SQLException {
        // 验证课题是否存在
        Project project = projectDAO.findById(projectId);
        if (project == null) {
            throw new IllegalArgumentException("课题不存在");
        }

        // 验证参数
        if (groupName == null || groupName.trim().isEmpty()) {
            throw new IllegalArgumentException("小组名称不能为空");
        }
        if (maxMembers == null || maxMembers < 1 || maxMembers > 10) {
            throw new IllegalArgumentException("最大成员数必须在1-10之间");
        }

        // 检查学生是否已选题
        List<com.graduation.model.Selection> selections = selectionDAO.findByStudentId(leaderId);
        if (selections == null || selections.isEmpty()) {
            throw new IllegalStateException("请先选择课题后再创建小组");
        }

        // 创建小组
        ProjectGroup group = new ProjectGroup(projectId, leaderId, groupName.trim(), maxMembers, description);
        int groupId = projectGroupDAO.insert(group);

        // 自动添加组长为成员
        GroupMember leader = new GroupMember(groupId, leaderId, "leader");
        groupMemberDAO.insert(leader);

        return groupId;
    }

    /**
     * 加入小组
     * @param groupId 小组ID
     * @param studentId 学生ID
     */
    public void joinGroup(Integer groupId, Integer studentId) throws SQLException {
        ProjectGroup group = projectGroupDAO.findById(groupId);
        if (group == null) {
            throw new IllegalArgumentException("小组不存在");
        }

        // 检查小组是否已满
        if (group.isFull()) {
            throw new IllegalStateException("小组已满，无法加入");
        }

        // 检查学生是否已加入该小组
        if (groupMemberDAO.isMemberOfGroup(studentId, groupId)) {
            throw new IllegalStateException("你已经是该小组成员");
        }

        // 检查学生是否已选题
        List<com.graduation.model.Selection> selections = selectionDAO.findByStudentId(studentId);
        if (selections == null || selections.isEmpty()) {
            throw new IllegalStateException("请先选择课题后再加入小组");
        }

        // 添加为普通成员
        GroupMember member = new GroupMember(groupId, studentId, "member");
        groupMemberDAO.insert(member);
    }

    /**
     * 退出小组
     * @param groupId 小组ID
     * @param studentId 学生ID
     */
    public void leaveGroup(Integer groupId, Integer studentId) throws SQLException {
        ProjectGroup group = projectGroupDAO.findById(groupId);
        if (group == null) {
            throw new IllegalArgumentException("小组不存在");
        }

        // 检查是否是成员
        if (!groupMemberDAO.isMemberOfGroup(studentId, groupId)) {
            throw new IllegalStateException("你不是该小组成员");
        }

        // 组长不能退出，需要先转让或解散小组
        if (group.getLeaderId().equals(studentId)) {
            throw new IllegalStateException("组长不能退出小组，请先转让组长或解散小组");
        }

        // 退出小组
        groupMemberDAO.deleteByStudentAndGroup(studentId, groupId);
    }

    /**
     * 编辑小组信息
     * @param groupId 小组ID
     * @param leaderId 当前组长ID
     * @param groupName 新小组名称
     * @param maxMembers 新最大成员数
     * @param description 新描述
     */
    public void editGroup(Integer groupId, Integer leaderId, String groupName, Integer maxMembers, String description) throws SQLException {
        ProjectGroup group = projectGroupDAO.findById(groupId);
        if (group == null) {
            throw new IllegalArgumentException("小组不存在");
        }

        // 只有组长可以编辑
        if (!group.getLeaderId().equals(leaderId)) {
            throw new IllegalStateException("只有组长可以编辑小组信息");
        }

        // 验证参数
        if (groupName == null || groupName.trim().isEmpty()) {
            throw new IllegalArgumentException("小组名称不能为空");
        }
        if (maxMembers != null && (maxMembers < 1 || maxMembers > 10)) {
            throw new IllegalArgumentException("最大成员数必须在1-10之间");
        }

        // 检查当前成员数是否超过新的最大成员数
        if (maxMembers != null && group.getCurrentMembers() != null && group.getCurrentMembers() > maxMembers) {
            throw new IllegalArgumentException("当前成员数已超过设定的最大值，请先移除部分成员");
        }

        group.setGroupName(groupName.trim());
        if (maxMembers != null) {
            group.setMaxMembers(maxMembers);
        }
        group.setDescription(description);

        projectGroupDAO.update(group);
    }

    /**
     * 转让组长
     * @param groupId 小组ID
     * @param currentLeaderId 当前组长ID
     * @param newLeaderId 新组长ID
     */
    public void transferLeader(Integer groupId, Integer currentLeaderId, Integer newLeaderId) throws SQLException {
        ProjectGroup group = projectGroupDAO.findById(groupId);
        if (group == null) {
            throw new IllegalArgumentException("小组不存在");
        }

        // 只有当前组长可以转让
        if (!group.getLeaderId().equals(currentLeaderId)) {
            throw new IllegalStateException("只有当前组长可以转让组长权限");
        }

        // 新组长必须是成员
        if (!groupMemberDAO.isMemberOfGroup(newLeaderId, groupId)) {
            throw new IllegalStateException("新组长必须是小组成员");
        }

        // 更新旧组长为成员
        List<GroupMember> members = groupMemberDAO.findByGroupId(groupId);
        for (GroupMember member : members) {
            if (member.getStudentId().equals(currentLeaderId)) {
                groupMemberDAO.updateRole(member.getGmId(), "member");
                break;
            }
        }

        // 更新小组的leader_id
        group.setLeaderId(newLeaderId);
        projectGroupDAO.update(group);

        // 更新新组长角色
        for (GroupMember member : members) {
            if (member.getStudentId().equals(newLeaderId)) {
                groupMemberDAO.updateRole(member.getGmId(), "leader");
                break;
            }
        }
    }

    /**
     * 移除小组成员
     * @param groupId 小组ID
     * @param leaderId 组长ID
     * @param studentId 要移除的学生ID
     */
    public void removeMember(Integer groupId, Integer leaderId, Integer studentId) throws SQLException {
        ProjectGroup group = projectGroupDAO.findById(groupId);
        if (group == null) {
            throw new IllegalArgumentException("小组不存在");
        }

        // 只有组长可以移除成员
        if (!group.getLeaderId().equals(leaderId)) {
            throw new IllegalStateException("只有组长可以移除成员");
        }

        // 不能移除组长
        if (group.getLeaderId().equals(studentId)) {
            throw new IllegalStateException("不能移除组长，请使用转让组长功能");
        }

        // 移除成员
        groupMemberDAO.deleteByStudentAndGroup(studentId, groupId);
    }

    /**
     * 解散小组
     * @param groupId 小组ID
     * @param leaderId 组长ID
     */
    public void dissolveGroup(Integer groupId, Integer leaderId) throws SQLException {
        ProjectGroup group = projectGroupDAO.findById(groupId);
        if (group == null) {
            throw new IllegalArgumentException("小组不存在");
        }

        // 只有组长可以解散小组
        if (!group.getLeaderId().equals(leaderId)) {
            throw new IllegalStateException("只有组长可以解散小组");
        }

        // 删除所有成员
        groupMemberDAO.deleteByGroupId(groupId);

        // 删除小组
        projectGroupDAO.delete(groupId);
    }

    /**
     * 检查学生是否是某小组的组长
     * @param studentId 学生ID
     * @param groupId 小组ID
     * @return 是否是组长
     */
    public boolean isLeader(Integer studentId, Integer groupId) throws SQLException {
        ProjectGroup group = projectGroupDAO.findById(groupId);
        return group != null && group.getLeaderId().equals(studentId);
    }

    /**
     * 检查学生是否是某小组的成员
     * @param studentId 学生ID
     * @param groupId 小组ID
     * @return 是否是成员
     */
    public boolean isMember(Integer studentId, Integer groupId) throws SQLException {
        return groupMemberDAO.isMemberOfGroup(studentId, groupId);
    }
}
