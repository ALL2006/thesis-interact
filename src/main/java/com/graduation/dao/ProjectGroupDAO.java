package com.graduation.dao;

import com.graduation.model.ProjectGroup;

import java.sql.SQLException;
import java.util.List;

/**
 * 项目小组数据访问对象
 */
public class ProjectGroupDAO extends BaseDAO {

    /**
     * 根据ID查询单个小组（包含成员数）
     * @param groupId 小组ID
     * @return 小组对象
     */
    public ProjectGroup findById(Integer groupId) throws SQLException {
        String sql = "SELECT pg.*, u.real_name AS leader_name, p.title AS project_name, " +
                     "(SELECT COUNT(*) FROM group_member gm WHERE gm.group_id = pg.group_id) AS current_members " +
                     "FROM project_group pg " +
                     "LEFT JOIN user u ON pg.leader_id = u.user_id " +
                     "LEFT JOIN project p ON pg.project_id = p.project_id " +
                     "WHERE pg.group_id = ?";
        return executeQueryOne(sql, new Object[]{groupId}, ProjectGroup.class);
    }

    /**
     * 查询所有小组
     * @return 小组列表
     */
    public List<ProjectGroup> findAll() throws SQLException {
        String sql = "SELECT pg.*, u.real_name AS leader_name, p.title AS project_name, " +
                     "(SELECT COUNT(*) FROM group_member gm WHERE gm.group_id = pg.group_id) AS current_members " +
                     "FROM project_group pg " +
                     "LEFT JOIN user u ON pg.leader_id = u.user_id " +
                     "LEFT JOIN project p ON pg.project_id = p.project_id " +
                     "ORDER BY pg.create_time DESC";
        return executeQuery(sql, null, ProjectGroup.class);
    }

    /**
     * 根据课题ID查询小组
     * @param projectId 课题ID
     * @return 小组列表
     */
    public List<ProjectGroup> findByProjectId(Integer projectId) throws SQLException {
        String sql = "SELECT pg.*, u.real_name AS leader_name, " +
                     "(SELECT COUNT(*) FROM group_member gm WHERE gm.group_id = pg.group_id) AS current_members " +
                     "FROM project_group pg " +
                     "LEFT JOIN user u ON pg.leader_id = u.user_id " +
                     "WHERE pg.project_id = ? " +
                     "ORDER BY pg.create_time DESC";
        return executeQuery(sql, new Object[]{projectId}, ProjectGroup.class);
    }

    /**
     * 根据学生ID查询所在小组
     * @param studentId 学生ID
     * @return 小组列表
     */
    public List<ProjectGroup> findByStudentId(Integer studentId) throws SQLException {
        String sql = "SELECT pg.*, u.real_name AS leader_name, p.title AS project_name, " +
                     "(SELECT COUNT(*) FROM group_member gm WHERE gm.group_id = pg.group_id) AS current_members " +
                     "FROM project_group pg " +
                     "LEFT JOIN user u ON pg.leader_id = u.user_id " +
                     "LEFT JOIN project p ON pg.project_id = p.project_id " +
                     "INNER JOIN group_member gm ON pg.group_id = gm.group_id " +
                     "WHERE gm.student_id = ? " +
                     "ORDER BY pg.create_time DESC";
        return executeQuery(sql, new Object[]{studentId}, ProjectGroup.class);
    }

    /**
     * 根据组长ID查询小组
     * @param leaderId 组长ID
     * @return 小组列表
     */
    public List<ProjectGroup> findByLeaderId(Integer leaderId) throws SQLException {
        String sql = "SELECT pg.*, u.real_name AS leader_name, p.title AS project_name, " +
                     "(SELECT COUNT(*) FROM group_member gm WHERE gm.group_id = pg.group_id) AS current_members " +
                     "FROM project_group pg " +
                     "LEFT JOIN user u ON pg.leader_id = u.user_id " +
                     "LEFT JOIN project p ON pg.project_id = p.project_id " +
                     "WHERE pg.leader_id = ? " +
                     "ORDER BY pg.create_time DESC";
        return executeQuery(sql, new Object[]{leaderId}, ProjectGroup.class);
    }

    /**
     * 插入小组
     * @param group 小组对象
     * @return 自增ID
     */
    public int insert(ProjectGroup group) throws SQLException {
        String sql = "INSERT INTO project_group (project_id, leader_id, group_name, max_members, description) VALUES (?, ?, ?, ?, ?)";
        return executeInsert(sql, new Object[]{
            group.getProjectId(),
            group.getLeaderId(),
            group.getGroupName(),
            group.getMaxMembers(),
            group.getDescription()
        });
    }

    /**
     * 更新小组
     * @param group 小组对象
     * @return 影响的行数
     */
    public int update(ProjectGroup group) throws SQLException {
        String sql = "UPDATE project_group SET group_name = ?, max_members = ?, description = ? WHERE group_id = ?";
        return executeUpdate(sql, new Object[]{
            group.getGroupName(),
            group.getMaxMembers(),
            group.getDescription(),
            group.getGroupId()
        });
    }

    /**
     * 删除小组（CASCADE会自动删除成员）
     * @param groupId 小组ID
     * @return 影响的行数
     */
    public int delete(Integer groupId) throws SQLException {
        String sql = "DELETE FROM project_group WHERE group_id = ?";
        return executeUpdate(sql, new Object[]{groupId});
    }

    /**
     * 统计课题的小组数量
     * @param projectId 课题ID
     * @return 小组数量
     */
    public int countByProjectId(Integer projectId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM project_group WHERE project_id = ?";
        Object result = executeScalar(sql, new Object[]{projectId});
        return result != null ? ((Number) result).intValue() : 0;
    }

    /**
     * 统计所有小组数量
     * @return 小组数量
     */
    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM project_group";
        Object result = executeScalar(sql, null);
        return result != null ? ((Number) result).intValue() : 0;
    }
}
