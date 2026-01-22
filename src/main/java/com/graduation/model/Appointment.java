package com.graduation.model;

import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

/**
 * 预约实体类
 */
public class Appointment {
    private Integer aptId;
    private Integer teacherId;
    private Integer studentId;
    private Date aptDate;
    private Time aptTime;
    private Integer duration;
    private String status;
    private String notes;
    private Timestamp createTime;
    private Timestamp updateTime;

    // 关联查询字段
    private String teacherName;
    private String studentName;

    public Appointment() {
    }

    public Appointment(Integer teacherId, Integer studentId, Date aptDate, Time aptTime, Integer duration, String status, String notes) {
        this.teacherId = teacherId;
        this.studentId = studentId;
        this.aptDate = aptDate;
        this.aptTime = aptTime;
        this.duration = duration;
        this.status = status;
        this.notes = notes;
    }

    // 判断是否为待确认状态
    public boolean isPending() {
        return "pending".equals(status);
    }

    // 判断是否已确认
    public boolean isConfirmed() {
        return "confirmed".equals(status);
    }

    // 判断是否已取消
    public boolean isCancelled() {
        return "cancelled".equals(status);
    }

    // 判断是否已完成
    public boolean isCompleted() {
        return "completed".equals(status);
    }

    // 获取状态描述
    public String getStatusText() {
        switch (status) {
            case "pending": return "待确认";
            case "confirmed": return "已确认";
            case "cancelled": return "已取消";
            case "completed": return "已完成";
            default: return status;
        }
    }

    // Getters and Setters
    public Integer getAptId() {
        return aptId;
    }

    public void setAptId(Integer aptId) {
        this.aptId = aptId;
    }

    public Integer getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Integer teacherId) {
        this.teacherId = teacherId;
    }

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public Date getAptDate() {
        return aptDate;
    }

    public void setAptDate(Date aptDate) {
        this.aptDate = aptDate;
    }

    public Time getAptTime() {
        return aptTime;
    }

    public void setAptTime(Time aptTime) {
        this.aptTime = aptTime;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Timestamp getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Timestamp createTime) {
        this.createTime = createTime;
    }

    public Timestamp getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Timestamp updateTime) {
        this.updateTime = updateTime;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "aptId=" + aptId +
                ", teacherId=" + teacherId +
                ", studentId=" + studentId +
                ", aptDate=" + aptDate +
                ", aptTime=" + aptTime +
                ", duration=" + duration +
                ", status='" + status + '\'' +
                ", createTime=" + createTime +
                '}';
    }
}
