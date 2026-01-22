package com.graduation.model;

import java.sql.Timestamp;

/**
 * 项目小组实体类
 */
public class ProjectGroup {
    private Integer groupId;
    private Integer projectId;
    private Integer leaderId;
    private String groupName;
    private Integer maxMembers;
    private String description;
    private Timestamp createTime;

    // 关联查询字段
    private Integer currentMembers;
    private String leaderName;
    private String projectName;

    public ProjectGroup() {
    }

    public ProjectGroup(Integer projectId, Integer leaderId, String groupName, Integer maxMembers, String description) {
        this.projectId = projectId;
        this.leaderId = leaderId;
        this.groupName = groupName;
        this.maxMembers = maxMembers;
        this.description = description;
    }

    // 判断小组是否已满
    public boolean isFull() {
        return currentMembers != null && currentMembers >= maxMembers;
    }

    // Getters and Setters
    public Integer getGroupId() {
        return groupId;
    }

    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
    }

    public Integer getProjectId() {
        return projectId;
    }

    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }

    public Integer getLeaderId() {
        return leaderId;
    }

    public void setLeaderId(Integer leaderId) {
        this.leaderId = leaderId;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public Integer getMaxMembers() {
        return maxMembers;
    }

    public void setMaxMembers(Integer maxMembers) {
        this.maxMembers = maxMembers;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    public Integer getCurrentMembers() {
        return currentMembers;
    }

    public void setCurrentMembers(Integer currentMembers) {
        this.currentMembers = currentMembers;
    }

    public String getLeaderName() {
        return leaderName;
    }

    public void setLeaderName(String leaderName) {
        this.leaderName = leaderName;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    @Override
    public String toString() {
        return "ProjectGroup{" +
                "groupId=" + groupId +
                ", projectId=" + projectId +
                ", leaderId=" + leaderId +
                ", groupName='" + groupName + '\'' +
                ", maxMembers=" + maxMembers +
                ", currentMembers=" + currentMembers +
                '}';
    }
}
