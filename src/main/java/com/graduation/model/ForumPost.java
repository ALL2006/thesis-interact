package com.graduation.model;

import java.sql.Timestamp;

/**
 * 论坛帖子实体类
 */
public class ForumPost {
    private Integer postId;
    private Integer projectId;
    private Integer userId;
    private String title;
    private String content;
    private Integer parentId;
    private Timestamp createTime;

    // 关联查询字段
    private String userName;
    private String projectName;
    private Integer replyCount;

    public ForumPost() {
    }

    public ForumPost(Integer projectId, Integer userId, String title, String content, Integer parentId) {
        this.projectId = projectId;
        this.userId = userId;
        this.title = title;
        this.content = content;
        this.parentId = parentId;
    }

    // 判断是否为回复
    public boolean isReply() {
        return parentId != null;
    }

    // Getters and Setters
    public Integer getPostId() {
        return postId;
    }

    public void setPostId(Integer postId) {
        this.postId = postId;
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Integer getReplyCount() {
        return replyCount;
    }

    public void setReplyCount(Integer replyCount) {
        this.replyCount = replyCount;
    }

    @Override
    public String toString() {
        return "ForumPost{" +
                "postId=" + postId +
                ", projectId=" + projectId +
                ", userId=" + userId +
                ", title='" + title + '\'' +
                ", parentId=" + parentId +
                ", createTime=" + createTime +
                '}';
    }
}
