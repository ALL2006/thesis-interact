package com.graduation.dao;

import com.graduation.model.GroupMember;

import java.sql.SQLException;
import java.util.List;

/**
 * 小组成员数据访问对象
 */
public class GroupMemberDAO extends BaseDAO {

    /**
     * 根据ID查询单个成员
     * @param gmId 成员ID
     * @return 成员对象
     */
    public GroupMember findById(Integer gmId) throws SQLException {
        String sql = "SELECT gm.*, u.real_name AS student_name, pg.group_name " +
                     "FROM group_member gm " +
                     "LEFT JOIN user u ON gm.student_id = u.user_id " +
                     "LEFT JOIN project_group pg ON gm.group_id = pg.group_id " +
                     "WHERE gm.gm_id = ?";
        return executeQueryOne(sql, new Object[]{gmId}, GroupMember.class);
    }

    /**
     * 根据小组ID查询所有成员
     * @param groupId 小组ID
     * @return 成员列表
     */
    public List<GroupMember> findByGroupId(Integer groupId) throws SQLException {
        String sql = "SELECT gm.*, u.real_name AS student_name, pg.group_name " +
                     "FROM group_member gm " +
                     "LEFT JOIN user u ON gm.student_id = u.user_id " +
                     "LEFT JOIN project_group pg ON gm.group_id = pg.group_id " +
                     "WHERE gm.group_id = ? " +
                     "ORDER BY gm.join_time ASC";
        return executeQuery(sql, new Object[]{groupId}, GroupMember.class);
    }

    /**
     * 根据学生ID查询所在小组
     * @param studentId 学生ID
     * @return 成员列表
     */
    public List<GroupMember> findByStudentId(Integer studentId) throws SQLException {
        String sql = "SELECT gm.*, u.real_name AS student_name, pg.group_name " +
                     "FROM group_member gm " +
                     "LEFT JOIN user u ON gm.student_id = u.user_id " +
                     "LEFT JOIN project_group pg ON gm.group_id = pg.group_id " +
                     "WHERE gm.student_id = ?";
        return executeQuery(sql, new Object[]{studentId}, GroupMember.class);
    }

    /**
     * 检查学生是否是某小组成员
     * @param studentId 学生ID
     * @param groupId 小组ID
     * @return 是否是成员
     */
    public boolean isMemberOfGroup(Integer studentId, Integer groupId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM group_member WHERE student_id = ? AND group_id = ?";
        Object result = executeScalar(sql, new Object[]{studentId, groupId});
        return result != null && ((Number) result).intValue() > 0;
    }

    /**
     * 添加成员到小组
     * @param member 成员对象
     * @return 自增ID
     */
    public int insert(GroupMember member) throws SQLException {
        String sql = "INSERT INTO group_member (group_id, student_id, role) VALUES (?, ?, ?)";
        return executeInsert(sql, new Object[]{
            member.getGroupId(),
            member.getStudentId(),
            member.getRole()
        });
    }

    /**
     * 更新成员角色
     * @param gmId 成员ID
     * @param role 新角色
     * @return 影响的行数
     */
    public int updateRole(Integer gmId, String role) throws SQLException {
        String sql = "UPDATE group_member SET role = ? WHERE gm_id = ?";
        return executeUpdate(sql, new Object[]{role, gmId});
    }

    /**
     * 删除成员
     * @param gmId 成员ID
     * @return 影响的行数
     */
    public int delete(Integer gmId) throws SQLException {
        String sql = "DELETE FROM group_member WHERE gm_id = ?";
        return executeUpdate(sql, new Object[]{gmId});
    }

    /**
     * 从小组中删除学生
     * @param studentId 学生ID
     * @param groupId 小组ID
     * @return 影响的行数
     */
    public int deleteByStudentAndGroup(Integer studentId, Integer groupId) throws SQLException {
        String sql = "DELETE FROM group_member WHERE student_id = ? AND group_id = ?";
        return executeUpdate(sql, new Object[]{studentId, groupId});
    }

    /**
     * 删除小组的所有成员
     * @param groupId 小组ID
     * @return 影响的行数
     */
    public int deleteByGroupId(Integer groupId) throws SQLException {
        String sql = "DELETE FROM group_member WHERE group_id = ?";
        return executeUpdate(sql, new Object[]{groupId});
    }

    /**
     * 统计小组成员数量
     * @param groupId 小组ID
     * @return 成员数量
     */
    public int countByGroupId(Integer groupId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM group_member WHERE group_id = ?";
        Object result = executeScalar(sql, new Object[]{groupId});
        return result != null ? ((Number) result).intValue() : 0;
    }

    /**
     * 统计学生加入的小组数量
     * @param studentId 学生ID
     * @return 小组数量
     */
    public int countByStudentId(Integer studentId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM group_member WHERE student_id = ?";
        Object result = executeScalar(sql, new Object[]{studentId});
        return result != null ? ((Number) result).intValue() : 0;
    }

    /**
     * 查询所有成员
     * @return 成员列表
     */
    public List<GroupMember> findAll() throws SQLException {
        String sql = "SELECT gm.*, u.real_name AS student_name, pg.group_name " +
                     "FROM group_member gm " +
                     "LEFT JOIN user u ON gm.student_id = u.user_id " +
                     "LEFT JOIN project_group pg ON gm.group_id = pg.group_id " +
                     "ORDER BY gm.join_time DESC";
        return executeQuery(sql, null, GroupMember.class);
    }
}
