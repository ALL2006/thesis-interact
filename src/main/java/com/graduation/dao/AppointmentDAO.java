package com.graduation.dao;

import com.graduation.model.Appointment;

import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.List;

/**
 * 预约数据访问对象
 */
public class AppointmentDAO extends BaseDAO {

    /**
     * 根据ID查询单个预约
     * @param aptId 预约ID
     * @return 预约对象
     */
    public Appointment findById(Integer aptId) throws SQLException {
        String sql = "SELECT a.*, " +
                     "t.real_name AS teacher_name, " +
                     "s.real_name AS student_name " +
                     "FROM appointment a " +
                     "LEFT JOIN user t ON a.teacher_id = t.user_id " +
                     "LEFT JOIN user s ON a.student_id = s.user_id " +
                     "WHERE a.apt_id = ?";
        return executeQueryOne(sql, new Object[]{aptId}, Appointment.class);
    }

    /**
     * 查询所有预约
     * @return 预约列表
     */
    public List<Appointment> findAll() throws SQLException {
        String sql = "SELECT a.*, " +
                     "t.real_name AS teacher_name, " +
                     "s.real_name AS student_name " +
                     "FROM appointment a " +
                     "LEFT JOIN user t ON a.teacher_id = t.user_id " +
                     "LEFT JOIN user s ON a.student_id = s.user_id " +
                     "ORDER BY a.apt_date DESC, a.apt_time DESC";
        return executeQuery(sql, null, Appointment.class);
    }

    /**
     * 根据教师ID查询预约
     * @param teacherId 教师ID
     * @return 预约列表
     */
    public List<Appointment> findByTeacherId(Integer teacherId) throws SQLException {
        String sql = "SELECT a.*, t.real_name AS teacher_name, s.real_name AS student_name " +
                     "FROM appointment a " +
                     "LEFT JOIN user t ON a.teacher_id = t.user_id " +
                     "LEFT JOIN user s ON a.student_id = s.user_id " +
                     "WHERE a.teacher_id = ? " +
                     "ORDER BY a.apt_date ASC, a.apt_time ASC";
        return executeQuery(sql, new Object[]{teacherId}, Appointment.class);
    }

    /**
     * 根据学生ID查询预约
     * @param studentId 学生ID
     * @return 预约列表
     */
    public List<Appointment> findByStudentId(Integer studentId) throws SQLException {
        String sql = "SELECT a.*, t.real_name AS teacher_name, s.real_name AS student_name " +
                     "FROM appointment a " +
                     "LEFT JOIN user t ON a.teacher_id = t.user_id " +
                     "LEFT JOIN user s ON a.student_id = s.user_id " +
                     "WHERE a.student_id = ? " +
                     "ORDER BY a.apt_date ASC, a.apt_time ASC";
        return executeQuery(sql, new Object[]{studentId}, Appointment.class);
    }

    /**
     * 根据状态查询预约
     * @param status 状态
     * @return 预约列表
     */
    public List<Appointment> findByStatus(String status) throws SQLException {
        String sql = "SELECT a.*, t.real_name AS teacher_name, s.real_name AS student_name " +
                     "FROM appointment a " +
                     "LEFT JOIN user t ON a.teacher_id = t.user_id " +
                     "LEFT JOIN user s ON a.student_id = s.user_id " +
                     "WHERE a.status = ? " +
                     "ORDER BY a.apt_date ASC, a.apt_time ASC";
        return executeQuery(sql, new Object[]{status}, Appointment.class);
    }

    /**
     * 根据教师ID和状态查询预约
     * @param teacherId 教师ID
     * @param status 状态
     * @return 预约列表
     */
    public List<Appointment> findByTeacherAndStatus(Integer teacherId, String status) throws SQLException {
        String sql = "SELECT a.*, t.real_name AS teacher_name, s.real_name AS student_name " +
                     "FROM appointment a " +
                     "LEFT JOIN user t ON a.teacher_id = t.user_id " +
                     "LEFT JOIN user s ON a.student_id = s.user_id " +
                     "WHERE a.teacher_id = ? AND a.status = ? " +
                     "ORDER BY a.apt_date ASC, a.apt_time ASC";
        return executeQuery(sql, new Object[]{teacherId, status}, Appointment.class);
    }

    /**
     * 检查时间段是否有冲突（关键方法，防止重复预约）
     * @param teacherId 教师ID
     * @param aptDate 预约日期
     * @param aptTime 预约时间
     * @param excludeAptId 排除的预约ID（用于更新时排除自己）
     * @return 是否有冲突
     */
    public boolean hasTimeConflict(Integer teacherId, Date aptDate, Time aptTime, Integer excludeAptId) throws SQLException {
        StringBuilder sql = new StringBuilder(
            "SELECT COUNT(*) FROM appointment " +
            "WHERE teacher_id = ? AND apt_date = ? AND apt_time = ? " +
            "AND status NOT IN ('cancelled', 'completed')"
        );

        Object[] params;
        if (excludeAptId != null) {
            sql.append(" AND apt_id != ?");
            params = new Object[]{teacherId, aptDate, aptTime, excludeAptId};
        } else {
            params = new Object[]{teacherId, aptDate, aptTime};
        }

        Object result = executeScalar(sql.toString(), params);
        return result != null && ((Number) result).intValue() > 0;
    }

    /**
     * 插入预约
     * @param apt 预约对象
     * @return 自增ID
     */
    public int insert(Appointment apt) throws SQLException {
        String sql = "INSERT INTO appointment (teacher_id, student_id, apt_date, apt_time, duration, status, notes) VALUES (?, ?, ?, ?, ?, ?, ?)";
        return executeInsert(sql, new Object[]{
            apt.getTeacherId(),
            apt.getStudentId(),
            apt.getAptDate(),
            apt.getAptTime(),
            apt.getDuration(),
            apt.getStatus(),
            apt.getNotes()
        });
    }

    /**
     * 更新预约
     * @param apt 预约对象
     * @return 影响的行数
     */
    public int update(Appointment apt) throws SQLException {
        String sql = "UPDATE appointment SET apt_date = ?, apt_time = ?, duration = ?, status = ?, notes = ? WHERE apt_id = ?";
        return executeUpdate(sql, new Object[]{
            apt.getAptDate(),
            apt.getAptTime(),
            apt.getDuration(),
            apt.getStatus(),
            apt.getNotes(),
            apt.getAptId()
        });
    }

    /**
     * 更新预约状态
     * @param aptId 预约ID
     * @param status 新状态
     * @return 影响的行数
     */
    public int updateStatus(Integer aptId, String status) throws SQLException {
        String sql = "UPDATE appointment SET status = ? WHERE apt_id = ?";
        return executeUpdate(sql, new Object[]{status, aptId});
    }

    /**
     * 删除预约
     * @param aptId 预约ID
     * @return 影响的行数
     */
    public int delete(Integer aptId) throws SQLException {
        String sql = "DELETE FROM appointment WHERE apt_id = ?";
        return executeUpdate(sql, new Object[]{aptId});
    }

    /**
     * 统计教师的所有预约数量
     * @param teacherId 教师ID
     * @return 预约数量
     */
    public int countByTeacherId(Integer teacherId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM appointment WHERE teacher_id = ?";
        Object result = executeScalar(sql, new Object[]{teacherId});
        return result != null ? ((Number) result).intValue() : 0;
    }

    /**
     * 统计教师某状态的预约数量
     * @param teacherId 教师ID
     * @param status 状态
     * @return 预约数量
     */
    public int countByTeacherAndStatus(Integer teacherId, String status) throws SQLException {
        String sql = "SELECT COUNT(*) FROM appointment WHERE teacher_id = ? AND status = ?";
        Object result = executeScalar(sql, new Object[]{teacherId, status});
        return result != null ? ((Number) result).intValue() : 0;
    }

    /**
     * 统计学生的预约数量
     * @param studentId 学生ID
     * @return 预约数量
     */
    public int countByStudentId(Integer studentId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM appointment WHERE student_id = ?";
        Object result = executeScalar(sql, new Object[]{studentId});
        return result != null ? ((Number) result).intValue() : 0;
    }

    /**
     * 统计所有预约数量
     * @return 预约数量
     */
    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM appointment";
        Object result = executeScalar(sql, null);
        return result != null ? ((Number) result).intValue() : 0;
    }

    /**
     * 根据日期范围查询教师的预约
     * @param teacherId 教师ID
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 预约列表
     */
    public List<Appointment> findByTeacherAndDateRange(Integer teacherId, Date startDate, Date endDate) throws SQLException {
        String sql = "SELECT a.*, t.real_name AS teacher_name, s.real_name AS student_name " +
                     "FROM appointment a " +
                     "LEFT JOIN user t ON a.teacher_id = t.user_id " +
                     "LEFT JOIN user s ON a.student_id = s.user_id " +
                     "WHERE a.teacher_id = ? AND a.apt_date BETWEEN ? AND ? " +
                     "ORDER BY a.apt_date ASC, a.apt_time ASC";
        return executeQuery(sql, new Object[]{teacherId, startDate, endDate}, Appointment.class);
    }
}
