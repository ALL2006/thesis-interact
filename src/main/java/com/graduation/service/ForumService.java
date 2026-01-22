package com.graduation.service;

import com.graduation.dao.ForumPostDAO;
import com.graduation.dao.ProjectDAO;
import com.graduation.model.ForumPost;
import com.graduation.model.Project;

import java.sql.SQLException;
import java.util.List;

/**
 * 论坛服务层
 */
public class ForumService {

    private ForumPostDAO forumPostDAO;
    private ProjectDAO projectDAO;

    public ForumService() {
        this.forumPostDAO = new ForumPostDAO();
        this.projectDAO = new ProjectDAO();
    }

    /**
     * 获取课题的所有主帖（含回复数）
     * @param projectId 课题ID
     * @return 帖子列表
     */
    public List<ForumPost> getPostsByProject(Integer projectId) throws SQLException {
        // 验证课题是否存在
        Project project = projectDAO.findById(projectId);
        if (project == null) {
            throw new IllegalArgumentException("课题不存在");
        }

        // 获取所有主帖
        List<ForumPost> posts = forumPostDAO.findByProjectId(projectId);

        // 添加回复数
        for (ForumPost post : posts) {
            int replyCount = forumPostDAO.countReplies(post.getPostId());
            post.setReplyCount(replyCount);
        }

        return posts;
    }

    /**
     * 获取帖子详情及回复
     * @param postId 帖子ID
     * @return 主帖
     */
    public ForumPost getPostWithReplies(Integer postId) throws SQLException {
        ForumPost post = forumPostDAO.findById(postId);
        if (post == null) {
            throw new IllegalArgumentException("帖子不存在");
        }
        return post;
    }

    /**
     * 获取帖子的所有回复
     * @param postId 帖子ID
     * @return 回复列表
     */
    public List<ForumPost> getReplies(Integer postId) throws SQLException {
        return forumPostDAO.findRepliesByParentId(postId);
    }

    /**
     * 发布主帖
     * @param projectId 课题ID
     * @param userId 用户ID
     * @param title 标题
     * @param content 内容
     * @return 新帖子ID
     */
    public int publishPost(Integer projectId, Integer userId, String title, String content) throws SQLException {
        // 验证课题是否存在
        Project project = projectDAO.findById(projectId);
        if (project == null) {
            throw new IllegalArgumentException("课题不存在");
        }

        // 验证参数
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("内容不能为空");
        }

        ForumPost post = new ForumPost(projectId, userId, title.trim(), content.trim(), null);
        return forumPostDAO.insert(post);
    }

    /**
     * 回复帖子
     * @param parentId 父帖ID
     * @param projectId 课题ID
     * @param userId 用户ID
     * @param content 回复内容
     * @return 新回复ID
     */
    public int replyPost(Integer parentId, Integer projectId, Integer userId, String content) throws SQLException {
        // 验证父帖是否存在
        ForumPost parentPost = forumPostDAO.findById(parentId);
        if (parentPost == null) {
            throw new IllegalArgumentException("帖子不存在");
        }

        // 验证内容
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("回复内容不能为空");
        }

        ForumPost reply = new ForumPost(projectId, userId, null, content.trim(), parentId);
        return forumPostDAO.insert(reply);
    }

    /**
     * 编辑帖子
     * @param postId 帖子ID
     * @param userId 当前用户ID
     * @param userRole 当前用户角色
     * @param title 新标题
     * @param content 新内容
     */
    public void editPost(Integer postId, Integer userId, String userRole, String title, String content) throws SQLException {
        ForumPost post = forumPostDAO.findById(postId);
        if (post == null) {
            throw new IllegalArgumentException("帖子不存在");
        }

        // 检查权限：只有发帖人或管理员可以编辑
        if (!userId.equals(post.getUserId()) && !"admin".equals(userRole)) {
            throw new IllegalStateException("没有权限编辑此帖子");
        }

        // 验证参数
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("内容不能为空");
        }

        post.setTitle(title.trim());
        post.setContent(content.trim());
        forumPostDAO.update(post);
    }

    /**
     * 删除帖子（如果是回复，只删除回复；如果是主帖，会级联删除所有回复）
     * @param postId 帖子ID
     * @param userId 当前用户ID
     * @param userRole 当前用户角色
     */
    public void deletePost(Integer postId, Integer userId, String userRole) throws SQLException {
        ForumPost post = forumPostDAO.findById(postId);
        if (post == null) {
            throw new IllegalArgumentException("帖子不存在");
        }

        // 检查权限：只有发帖人或管理员可以删除
        if (!userId.equals(post.getUserId()) && !"admin".equals(userRole)) {
            throw new IllegalStateException("没有权限删除此帖子");
        }

        forumPostDAO.delete(postId);
    }

    /**
     * 获取用户的所有帖子
     * @param userId 用户ID
     * @return 帖子列表
     */
    public List<ForumPost> getPostsByUser(Integer userId) throws SQLException {
        return forumPostDAO.findByUserId(userId);
    }

    /**
     * 获取所有帖子（管理员用）
     * @return 帖子列表
     */
    public List<ForumPost> getAllPosts() throws SQLException {
        return forumPostDAO.findAll();
    }

    /**
     * 统计课题的帖子数量
     * @param projectId 课题ID
     * @return 帖子数量
     */
    public int countPostsByProject(Integer projectId) throws SQLException {
        return forumPostDAO.countByProjectId(projectId);
    }

    /**
     * 统计帖子的回复数量
     * @param postId 帖子ID
     * @return 回复数量
     */
    public int countReplies(Integer postId) throws SQLException {
        return forumPostDAO.countReplies(postId);
    }
}
