package com.graduation.dao;

import com.graduation.model.ForumPost;

import java.sql.SQLException;
import java.util.List;

/**
 * 论坛帖子数据访问对象
 */
public class ForumPostDAO extends BaseDAO {

    /**
     * 根据课题ID查询所有主帖（不包括回复）
     * @param projectId 课题ID
     * @return 帖子列表
     */
    public List<ForumPost> findByProjectId(Integer projectId) throws SQLException {
        String sql = "SELECT fp.*, u.real_name AS user_name, p.title AS project_name " +
                     "FROM forum_post fp " +
                     "LEFT JOIN user u ON fp.user_id = u.user_id " +
                     "LEFT JOIN project p ON fp.project_id = p.project_id " +
                     "WHERE fp.project_id = ? AND fp.parent_id IS NULL " +
                     "ORDER BY fp.create_time DESC";
        return executeQuery(sql, new Object[]{projectId}, ForumPost.class);
    }

    /**
     * 根据父帖ID查询所有回复
     * @param parentId 父帖ID
     * @return 回复列表
     */
    public List<ForumPost> findRepliesByParentId(Integer parentId) throws SQLException {
        String sql = "SELECT fp.*, u.real_name AS user_name " +
                     "FROM forum_post fp " +
                     "LEFT JOIN user u ON fp.user_id = u.user_id " +
                     "WHERE fp.parent_id = ? " +
                     "ORDER BY fp.create_time ASC";
        return executeQuery(sql, new Object[]{parentId}, ForumPost.class);
    }

    /**
     * 根据ID查询单个帖子
     * @param postId 帖子ID
     * @return 帖子对象
     */
    public ForumPost findById(Integer postId) throws SQLException {
        String sql = "SELECT fp.*, u.real_name AS user_name, p.title AS project_name " +
                     "FROM forum_post fp " +
                     "LEFT JOIN user u ON fp.user_id = u.user_id " +
                     "LEFT JOIN project p ON fp.project_id = p.project_id " +
                     "WHERE fp.post_id = ?";
        return executeQueryOne(sql, new Object[]{postId}, ForumPost.class);
    }

    /**
     * 查询所有帖子
     * @return 帖子列表
     */
    public List<ForumPost> findAll() throws SQLException {
        String sql = "SELECT fp.*, u.real_name AS user_name, p.title AS project_name " +
                     "FROM forum_post fp " +
                     "LEFT JOIN user u ON fp.user_id = u.user_id " +
                     "LEFT JOIN project p ON fp.project_id = p.project_id " +
                     "ORDER BY fp.create_time DESC";
        return executeQuery(sql, null, ForumPost.class);
    }

    /**
     * 插入帖子（主帖或回复）
     * @param post 帖子对象
     * @return 自增ID
     */
    public int insert(ForumPost post) throws SQLException {
        String sql = "INSERT INTO forum_post (project_id, user_id, title, content, parent_id) VALUES (?, ?, ?, ?, ?)";
        return executeInsert(sql, new Object[]{
            post.getProjectId(),
            post.getUserId(),
            post.getTitle(),
            post.getContent(),
            post.getParentId()
        });
    }

    /**
     * 更新帖子
     * @param post 帖子对象
     * @return 影响的行数
     */
    public int update(ForumPost post) throws SQLException {
        String sql = "UPDATE forum_post SET title = ?, content = ? WHERE post_id = ?";
        return executeUpdate(sql, new Object[]{
            post.getTitle(),
            post.getContent(),
            post.getPostId()
        });
    }

    /**
     * 删除帖子（CASCADE会自动删除所有回复）
     * @param postId 帖子ID
     * @return 影响的行数
     */
    public int delete(Integer postId) throws SQLException {
        String sql = "DELETE FROM forum_post WHERE post_id = ?";
        return executeUpdate(sql, new Object[]{postId});
    }

    /**
     * 统计课题的帖子数量
     * @param projectId 课题ID
     * @return 帖子数量
     */
    public int countByProjectId(Integer projectId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM forum_post WHERE project_id = ?";
        Object result = executeScalar(sql, new Object[]{projectId});
        return result != null ? ((Number) result).intValue() : 0;
    }

    /**
     * 统计帖子的回复数量
     * @param postId 帖子ID
     * @return 回复数量
     */
    public int countReplies(Integer postId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM forum_post WHERE parent_id = ?";
        Object result = executeScalar(sql, new Object[]{postId});
        return result != null ? ((Number) result).intValue() : 0;
    }

    /**
     * 根据用户ID查询帖子
     * @param userId 用户ID
     * @return 帖子列表
     */
    public List<ForumPost> findByUserId(Integer userId) throws SQLException {
        String sql = "SELECT fp.*, u.real_name AS user_name, p.title AS project_name " +
                     "FROM forum_post fp " +
                     "LEFT JOIN user u ON fp.user_id = u.user_id " +
                     "LEFT JOIN project p ON fp.project_id = p.project_id " +
                     "WHERE fp.user_id = ? " +
                     "ORDER BY fp.create_time DESC";
        return executeQuery(sql, new Object[]{userId}, ForumPost.class);
    }
}
