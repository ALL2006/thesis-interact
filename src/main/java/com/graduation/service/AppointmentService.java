package com.graduation.service;

import com.graduation.dao.AppointmentDAO;
import com.graduation.dao.UserDAO;
import com.graduation.model.Appointment;
import com.graduation.model.User;

import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.List;

/**
 * 预约服务层
 */
public class AppointmentService {

    private AppointmentDAO appointmentDAO;
    private UserDAO userDAO;

    public AppointmentService() {
        this.appointmentDAO = new AppointmentDAO();
        this.userDAO = new UserDAO();
    }

    /**
     * 获取学生的所有预约
     * @param studentId 学生ID
     * @return 预约列表
     */
    public List<Appointment> getStudentAppointments(Integer studentId) throws SQLException {
        return appointmentDAO.findByStudentId(studentId);
    }

    /**
     * 获取教师的所有预约
     * @param teacherId 教师ID
     * @return 预约列表
     */
    public List<Appointment> getTeacherAppointments(Integer teacherId) throws SQLException {
        return appointmentDAO.findByTeacherId(teacherId);
    }

    /**
     * 获取教师待确认的预约
     * @param teacherId 教师ID
     * @return 预约列表
     */
    public List<Appointment> getPendingAppointments(Integer teacherId) throws SQLException {
        return appointmentDAO.findByTeacherAndStatus(teacherId, "pending");
    }

    /**
     * 根据状态获取教师的预约
     * @param teacherId 教师ID
     * @param status 状态
     * @return 预约列表
     */
    public List<Appointment> getTeacherAppointmentsByStatus(Integer teacherId, String status) throws SQLException {
        return appointmentDAO.findByTeacherAndStatus(teacherId, status);
    }

    /**
     * 获取预约详情
     * @param aptId 预约ID
     * @return 预约对象
     */
    public Appointment getAppointmentDetail(Integer aptId) throws SQLException {
        Appointment apt = appointmentDAO.findById(aptId);
        if (apt == null) {
            throw new IllegalArgumentException("预约不存在");
        }
        return apt;
    }

    /**
     * 创建预约
     * @param teacherId 教师ID
     * @param studentId 学生ID
     * @param aptDate 预约日期
     * @param aptTime 预约时间
     * @param duration 时长（分钟）
     * @param notes 备注
     * @return 新预约ID
     */
    public int createAppointment(Integer teacherId, Integer studentId, Date aptDate, Time aptTime, Integer duration, String notes) throws SQLException {
        // 验证教师是否存在
        User teacher = userDAO.findById(teacherId);
        if (teacher == null || !"teacher".equals(teacher.getRole())) {
            throw new IllegalArgumentException("教师不存在");
        }

        // 验证学生是否存在
        User student = userDAO.findById(studentId);
        if (student == null || !"student".equals(student.getRole())) {
            throw new IllegalArgumentException("学生不存在");
        }

        // 验证日期不能是过去
        Date today = new Date(System.currentTimeMillis());
        if (aptDate.before(today)) {
            throw new IllegalArgumentException("预约日期不能是过去的时间");
        }

        // 验证时长
        if (duration == null || duration < 15 || duration > 180) {
            throw new IllegalArgumentException("预约时长必须在15-180分钟之间");
        }

        // 检查时间段是否有冲突
        if (appointmentDAO.hasTimeConflict(teacherId, aptDate, aptTime, null)) {
            throw new IllegalStateException("该时间段已被预约，请选择其他时间");
        }

        // 创建预约（默认状态为待确认）
        Appointment apt = new Appointment(teacherId, studentId, aptDate, aptTime, duration, "pending", notes);
        return appointmentDAO.insert(apt);
    }

    /**
     * 确认预约
     * @param aptId 预约ID
     * @param teacherId 教师ID（验证权限）
     */
    public void confirmAppointment(Integer aptId, Integer teacherId) throws SQLException {
        Appointment apt = appointmentDAO.findById(aptId);
        if (apt == null) {
            throw new IllegalArgumentException("预约不存在");
        }

        // 只有教师可以确认预约
        if (!apt.getTeacherId().equals(teacherId)) {
            throw new IllegalStateException("只有该预约的教师可以确认");
        }

        // 只有待确认状态才能确认
        if (!apt.isPending()) {
            throw new IllegalStateException("只有待确认状态的预约可以确认");
        }

        appointmentDAO.updateStatus(aptId, "confirmed");
    }

    /**
     * 拒绝预约
     * @param aptId 预约ID
     * @param teacherId 教师ID（验证权限）
     */
    public void rejectAppointment(Integer aptId, Integer teacherId) throws SQLException {
        Appointment apt = appointmentDAO.findById(aptId);
        if (apt == null) {
            throw new IllegalArgumentException("预约不存在");
        }

        // 只有教师可以拒绝预约
        if (!apt.getTeacherId().equals(teacherId)) {
            throw new IllegalStateException("只有该预约的教师可以拒绝");
        }

        // 只有待确认状态才能拒绝
        if (!apt.isPending()) {
            throw new IllegalStateException("只有待确认状态的预约可以拒绝");
        }

        appointmentDAO.updateStatus(aptId, "cancelled");
    }

    /**
     * 完成预约
     * @param aptId 预约ID
     * @param teacherId 教师ID（验证权限）
     */
    public void completeAppointment(Integer aptId, Integer teacherId) throws SQLException {
        Appointment apt = appointmentDAO.findById(aptId);
        if (apt == null) {
            throw new IllegalArgumentException("预约不存在");
        }

        // 只有教师可以标记完成
        if (!apt.getTeacherId().equals(teacherId)) {
            throw new IllegalStateException("只有该预约的教师可以标记完成");
        }

        // 只有已确认状态才能标记完成
        if (!apt.isConfirmed()) {
            throw new IllegalStateException("只有已确认状态的预约可以标记完成");
        }

        appointmentDAO.updateStatus(aptId, "completed");
    }

    /**
     * 取消预约（学生操作）
     * @param aptId 预约ID
     * @param studentId 学生ID（验证权限）
     */
    public void cancelAppointment(Integer aptId, Integer studentId) throws SQLException {
        Appointment apt = appointmentDAO.findById(aptId);
        if (apt == null) {
            throw new IllegalArgumentException("预约不存在");
        }

        // 只有学生本人可以取消预约
        if (!apt.getStudentId().equals(studentId)) {
            throw new IllegalStateException("只有预约人可以取消预约");
        }

        // 只有待确认或已确认状态才能取消
        if (!apt.isPending() && !apt.isConfirmed()) {
            throw new IllegalStateException("该预约无法取消");
        }

        appointmentDAO.updateStatus(aptId, "cancelled");
    }

    /**
     * 修改预约时间
     * @param aptId 预约ID
     * @param studentId 学生ID（验证权限）
     * @param newDate 新日期
     * @param newTime 新时间
     * @param newNotes 新备注
     */
    public void rescheduleAppointment(Integer aptId, Integer studentId, Date newDate, Time newTime, String newNotes) throws SQLException {
        Appointment apt = appointmentDAO.findById(aptId);
        if (apt == null) {
            throw new IllegalArgumentException("预约不存在");
        }

        // 只有学生本人可以修改
        if (!apt.getStudentId().equals(studentId)) {
            throw new IllegalStateException("只有预约人可以修改预约");
        }

        // 只有待确认状态才能修改
        if (!apt.isPending()) {
            throw new IllegalStateException("只有待确认状态的预约可以修改");
        }

        // 验证日期不能是过去
        Date today = new Date(System.currentTimeMillis());
        if (newDate.before(today)) {
            throw new IllegalArgumentException("预约日期不能是过去的时间");
        }

        // 检查新时间段是否有冲突
        if (appointmentDAO.hasTimeConflict(apt.getTeacherId(), newDate, newTime, aptId)) {
            throw new IllegalStateException("该时间段已被预约，请选择其他时间");
        }

        // 更新预约
        apt.setAptDate(newDate);
        apt.setAptTime(newTime);
        apt.setNotes(newNotes);
        appointmentDAO.update(apt);
    }

    /**
     * 检查时间段是否可用
     * @param teacherId 教师ID
     * @param aptDate 日期
     * @param aptTime 时间
     * @return 是否可用
     */
    public boolean isTimeAvailable(Integer teacherId, Date aptDate, Time aptTime) throws SQLException {
        return !appointmentDAO.hasTimeConflict(teacherId, aptDate, aptTime, null);
    }

    /**
     * 获取教师某日期范围内的预约
     * @param teacherId 教师ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 预约列表
     */
    public List<Appointment> getTeacherAppointmentsInRange(Integer teacherId, Date startDate, Date endDate) throws SQLException {
        return appointmentDAO.findByTeacherAndDateRange(teacherId, startDate, endDate);
    }

    /**
     * 统计教师的待确认预约数量
     * @param teacherId 教师ID
     * @return 数量
     */
    public int countPendingByTeacher(Integer teacherId) throws SQLException {
        return appointmentDAO.countByTeacherAndStatus(teacherId, "pending");
    }

    /**
     * 统计学生的预约数量
     * @param studentId 学生ID
     * @return 数量
     */
    public int countByStudent(Integer studentId) throws SQLException {
        return appointmentDAO.countByStudentId(studentId);
    }

    /**
     * 获取所有预约（管理员用）
     * @return 预约列表
     */
    public List<Appointment> getAllAppointments() throws SQLException {
        return appointmentDAO.findAll();
    }

    /**
     * 根据状态获取预约（管理员用）
     * @param status 状态
     * @return 预约列表
     */
    public List<Appointment> getAppointmentsByStatus(String status) throws SQLException {
        return appointmentDAO.findByStatus(status);
    }
}
