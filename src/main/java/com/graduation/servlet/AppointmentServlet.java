package com.graduation.servlet;

import com.graduation.dao.AppointmentDAO;
import com.graduation.dao.UserDAO;
import com.graduation.model.Appointment;
import com.graduation.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.List;

/**
 * 预约Servlet
 */
public class AppointmentServlet extends HttpServlet {

    private AppointmentDAO appointmentDAO = new AppointmentDAO();
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        if (pathInfo == null) pathInfo = "";

        switch (pathInfo) {
            case "/list":
                handleList(request, response);
                break;
            case "/my":
                handleMyAppointments(request, response);
                break;
            case "/book":
                showBookForm(request, response);
                break;
            case "/detail":
                handleDetail(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        if (pathInfo == null) pathInfo = "";

        switch (pathInfo) {
            case "/book":
                handleBook(request, response);
                break;
            case "/confirm":
                handleConfirm(request, response);
                break;
            case "/cancel":
                handleCancel(request, response);
                break;
            case "/complete":
                handleComplete(request, response);
                break;
            case "/delete":
                handleDelete(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    /**
     * 显示预约列表（教师/管理员）
     */
    private void handleList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        if (!"teacher".equals(userRole) && !"admin".equals(userRole)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有教师和管理员可以查看预约列表");
            return;
        }

        try {
            List<Appointment> appointments;

            if ("teacher".equals(userRole)) {
                // 教师查看自己的预约
                appointments = appointmentDAO.findByTeacherId(userId);
            } else {
                // 管理员查看所有预约
                appointments = appointmentDAO.findAll();
            }

            request.setAttribute("appointments", appointments);
            request.getRequestDispatcher("/pages/teacher/appointment-list.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 显示我的预约（学生）
     */
    private void handleMyAppointments(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        if (!"student".equals(userRole)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有学生可以查看自己的预约");
            return;
        }

        try {
            List<Appointment> appointments = appointmentDAO.findByStudentId(userId);
            request.setAttribute("appointments", appointments);
            request.getRequestDispatcher("/pages/student/appointment-my.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 显示预约详情
     */
    private void handleDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String aptIdStr = request.getParameter("aptId");
        if (aptIdStr == null || aptIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "aptId required");
            return;
        }

        try {
            Appointment appointment = appointmentDAO.findById(Integer.parseInt(aptIdStr));
            if (appointment == null) {
                request.setAttribute("error", "预约不存在");
                request.getRequestDispatcher("/pages/error/404.jsp").forward(request, response);
                return;
            }

            request.setAttribute("appointment", appointment);
            request.getRequestDispatcher("/pages/common/appointment-detail.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 显示预约表单
     */
    private void showBookForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        if (!"student".equals(userRole)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有学生可以预约");
            return;
        }

        try {
            // 获取所有教师列表
            List<User> teachers = userDAO.findByRole("teacher");
            request.setAttribute("teachers", teachers);
            request.getRequestDispatcher("/pages/student/appointment-book.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 处理预约
     */
    private void handleBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        if (!"student".equals(userRole)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有学生可以预约");
            return;
        }

        String teacherIdStr = request.getParameter("teacherId");
        String aptDateStr = request.getParameter("aptDate");
        String aptTimeStr = request.getParameter("aptTime");

        if (teacherIdStr == null || aptDateStr == null || aptTimeStr == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Integer teacherId = Integer.parseInt(teacherIdStr);

            // 解析日期和时间
            Date aptDate = Date.valueOf(aptDateStr);
            Time aptTime = Time.valueOf(aptTimeStr + ":00");

            // 关键：检查时间冲突
            if (appointmentDAO.hasTimeConflict(teacherId, aptDate, aptTime, null)) {
                request.setAttribute("error", "该时段已被预约，请选择其他时间");
                showBookForm(request, response);
                return;
            }

            // 创建预约
            Appointment apt = new Appointment();
            apt.setTeacherId(teacherId);
            apt.setStudentId(userId);
            apt.setAptDate(aptDate);
            apt.setAptTime(aptTime);
            apt.setDuration(Integer.parseInt(request.getParameter("duration")));
            apt.setStatus("pending");
            apt.setNotes(request.getParameter("notes"));

            appointmentDAO.insert(apt);

            response.sendRedirect(request.getContextPath() + "/appointment/my?success=预约成功，等待教师确认");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "预约失败：" + e.getMessage());
            showBookForm(request, response);
        }
    }

    /**
     * 确认预约（教师）
     */
    private void handleConfirm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        if (!"teacher".equals(userRole) && !"admin".equals(userRole)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有教师和管理员可以确认预约");
            return;
        }

        String aptIdStr = request.getParameter("aptId");
        if (aptIdStr == null || aptIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Appointment apt = appointmentDAO.findById(Integer.parseInt(aptIdStr));

            // 教师只能确认自己的预约
            if ("teacher".equals(userRole) && !userId.equals(apt.getTeacherId())) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "只能确认自己的预约");
                return;
            }

            appointmentDAO.updateStatus(Integer.parseInt(aptIdStr), "confirmed");
            response.sendRedirect(request.getContextPath() + "/appointment/list?success=确认成功");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/appointment/list?error=" + e.getMessage());
        }
    }

    /**
     * 取消预约
     */
    private void handleCancel(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String aptIdStr = request.getParameter("aptId");
        if (aptIdStr == null || aptIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Integer aptId = Integer.parseInt(aptIdStr);
            Appointment apt = appointmentDAO.findById(aptId);

            // 检查权限：学生只能取消自己的预约，教师可以取消自己的预约
            boolean canCancel = false;
            if ("student".equals(userRole) && userId.equals(apt.getStudentId())) {
                canCancel = true;
            } else if ("teacher".equals(userRole) && userId.equals(apt.getTeacherId())) {
                canCancel = true;
            } else if ("admin".equals(userRole)) {
                canCancel = true;
            }

            if (!canCancel) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "没有权限取消此预约");
                return;
            }

            appointmentDAO.updateStatus(aptId, "cancelled");

            String redirectUrl = "student".equals(userRole) ? "/appointment/my" : "/appointment/list";
            response.sendRedirect(request.getContextPath() + redirectUrl + "?success=已取消预约");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/appointment/my?error=" + e.getMessage());
        }
    }

    /**
     * 完成预约（教师）
     */
    private void handleComplete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        if (!"teacher".equals(userRole) && !"admin".equals(userRole)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有教师和管理员可以完成预约");
            return;
        }

        String aptIdStr = request.getParameter("aptId");
        if (aptIdStr == null || aptIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Appointment apt = appointmentDAO.findById(Integer.parseInt(aptIdStr));

            // 教师只能完成自己的预约
            if ("teacher".equals(userRole) && !userId.equals(apt.getTeacherId())) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "只能完成自己的预约");
                return;
            }

            appointmentDAO.updateStatus(Integer.parseInt(aptIdStr), "completed");
            response.sendRedirect(request.getContextPath() + "/appointment/list?success=已标记为完成");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/appointment/list?error=" + e.getMessage());
        }
    }

    /**
     * 删除预约
     */
    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        if (!"admin".equals(userRole)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有管理员可以删除预约");
            return;
        }

        String aptIdStr = request.getParameter("aptId");
        if (aptIdStr == null || aptIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            appointmentDAO.delete(Integer.parseInt(aptIdStr));
            response.sendRedirect(request.getContextPath() + "/appointment/list?success=删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/appointment/list?error=" + e.getMessage());
        }
    }
}
