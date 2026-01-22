package com.graduation.model;

import java.sql.Timestamp;

/**
 * 小组成员实体类
 */
public class GroupMember {
    private Integer gmId;
    private Integer groupId;
    private Integer studentId;
    private String role;
    private Timestamp joinTime;

    // 关联查询字段
    private String studentName;
    private String groupName;

    public GroupMember() {
    }

    public GroupMember(Integer groupId, Integer studentId, String role) {
        this.groupId = groupId;
        this.studentId = studentId;
        this.role = role;
    }

    // 判断是否为组长
    public boolean isLeader() {
        return "leader".equals(role);
    }

    // Getters and Setters
    public Integer getGmId() {
        return gmId;
    }

    public void setGmId(Integer gmId) {
        this.gmId = gmId;
    }

    public Integer getGroupId() {
        return groupId;
    }

    public void setGroupId(Integer groupId) {
        this.groupId = groupId;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Timestamp getJoinTime() {
        return joinTime;
    }

    public void setJoinTime(Timestamp joinTime) {
        this.joinTime = joinTime;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    @Override
    public String toString() {
        return "GroupMember{" +
                "gmId=" + gmId +
                ", groupId=" + groupId +
                ", studentId=" + studentId +
                ", role='" + role + '\'' +
                ", joinTime=" + joinTime +
                '}';
    }
}
