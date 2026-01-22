package com.graduation.servlet;

import com.graduation.dao.DefenseDAO;
import com.graduation.dao.SelectionDAO;
import com.graduation.model.Defense;
import com.graduation.model.Selection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * 答辩管理Servlet
 */
public class DefenseServlet extends HttpServlet {

    private DefenseDAO defenseDAO = new DefenseDAO();
    private SelectionDAO selectionDAO = new SelectionDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        String requestURI = request.getRequestURI();
        String queryString = request.getQueryString();
        System.out.println("========== DefenseServlet.doGet ==========");
        System.out.println("请求URI: " + requestURI);
        System.out.println("PathInfo: [" + pathInfo + "]");
        System.out.println("QueryString: " + queryString);

        if (pathInfo == null) pathInfo = "";

        switch (pathInfo) {
            case "/list":
                handleList(request, response);
                break;
            case "/detail":
                handleDetail(request, response);
                break;
            case "/schedule":
                showScheduleForm(request, response);
                break;
            case "/score":
                showScoreForm(request, response);
                break;
            default:
                System.out.println("========== 404 NOT FOUND ==========");
                System.out.println("未匹配的路径: [" + pathInfo + "]");
                System.out.println("可用路径: /list, /detail, /schedule, /score");
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        String requestURI = request.getRequestURI();
        String queryString = request.getQueryString();
        System.out.println("========== DefenseServlet.doPost ==========");
        System.out.println("请求URI: " + requestURI);
        System.out.println("PathInfo: [" + pathInfo + "]");
        System.out.println("QueryString: " + queryString);

        if (pathInfo == null) pathInfo = "";

        switch (pathInfo) {
            case "/schedule":
                handleSchedule(request, response);
                break;
            case "/score":
                handleScore(request, response);
                break;
            case "/delete":
                handleDelete(request, response);
                break;
            default:
                System.out.println("========== 404 NOT FOUND ==========");
                System.out.println("未匹配的路径: [" + pathInfo + "]");
                System.out.println("可用路径: /schedule, /score, /delete");
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void handleList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("========== DefenseServlet.handleList ==========");
        String status = request.getParameter("status");
        System.out.println("状态参数: " + status);

        try {
            List<Defense> defenseList;

            if (status != null && !status.isEmpty()) {
                System.out.println("按状态查询答辩: " + status);
                defenseList = defenseDAO.findByStatus(status);
            } else {
                System.out.println("查询所有答辩...");
                defenseList = defenseDAO.findAll();
            }

            System.out.println("查询到 " + defenseList.size() + " 条答辩记录");
            request.setAttribute("defenseList", defenseList);
            request.getRequestDispatcher("/pages/admin/defense-list.jsp").forward(request, response);
        } catch (Exception e) {
            System.out.println("========== DefenseServlet 错误 ==========");
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常消息: " + e.getMessage());
            e.printStackTrace(System.out);
            request.setAttribute("error", "查询失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    private void handleDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("========== DefenseServlet.handleDetail ==========");
        String defenseIdStr = request.getParameter("id");
        System.out.println("答辩ID参数: " + defenseIdStr);

        if (defenseIdStr == null || defenseIdStr.isEmpty()) {
            System.out.println("错误：答辩ID参数为空");
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            int defenseId = Integer.parseInt(defenseIdStr);
            System.out.println("查询答辩ID: " + defenseId);

            Defense defense = defenseDAO.findById(defenseId);
            if (defense == null) {
                System.out.println("错误：答辩记录不存在，ID=" + defenseId);
                request.setAttribute("error", "答辩记录不存在");
                request.getRequestDispatcher("/pages/error/404.jsp").forward(request, response);
                return;
            }

            System.out.println("查询成功，答辩信息: " + defense);
            request.setAttribute("defense", defense);
            request.getRequestDispatcher("/pages/common/defense-detail.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            System.out.println("错误：答辩ID格式不正确 - " + defenseIdStr);
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常消息: " + e.getMessage());
            e.printStackTrace(System.out);
            request.setAttribute("error", "答辩ID格式不正确");
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        } catch (Exception e) {
            System.out.println("========== DefenseServlet.handleDetail 错误 ==========");
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常消息: " + e.getMessage());
            e.printStackTrace(System.out);
            request.setAttribute("error", "查询失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    private void showScheduleForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String selectionIdStr = request.getParameter("selectionId");
        if (selectionIdStr != null && !selectionIdStr.isEmpty()) {
            try {
                Selection selection = selectionDAO.findById(Integer.parseInt(selectionIdStr));
                request.setAttribute("selection", selection);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        request.getRequestDispatcher("/pages/admin/defense-schedule.jsp").forward(request, response);
    }

    private void showScoreForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String defenseIdStr = request.getParameter("id");
        if (defenseIdStr == null || defenseIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Defense defense = defenseDAO.findById(Integer.parseInt(defenseIdStr));
            if (defense == null) {
                request.setAttribute("error", "答辩记录不存在");
                request.getRequestDispatcher("/pages/error/404.jsp").forward(request, response);
                return;
            }

            request.setAttribute("defense", defense);
            request.getRequestDispatcher("/pages/admin/defense-score.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "查询失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    private void handleSchedule(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String projectIdStr = request.getParameter("projectId");
        String studentIdStr = request.getParameter("studentId");
        String defenseDate = request.getParameter("defenseDate");
        String defenseTime = request.getParameter("defenseTime");
        String defenseRoom = request.getParameter("defenseRoom");

        if (projectIdStr == null || studentIdStr == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Defense defense = new Defense();
            defense.setProjectId(Integer.parseInt(projectIdStr));
            defense.setStudentId(Integer.parseInt(studentIdStr));
            defense.setDefenseDate(java.sql.Date.valueOf(defenseDate));
            defense.setDefenseTime(java.sql.Time.valueOf(defenseTime));
            defense.setDefenseRoom(defenseRoom);
            defense.setStatus("scheduled");

            defenseDAO.insert(defense);
            response.sendRedirect(request.getContextPath() + "/defense/list?success=安排成功");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "安排失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/admin/defense-schedule.jsp").forward(request, response);
        }
    }

    private void handleScore(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String defenseIdStr = request.getParameter("defenseId");
        String scoreStr = request.getParameter("score");
        String comment = request.getParameter("comment");

        if (defenseIdStr == null || scoreStr == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            BigDecimal score = new BigDecimal(scoreStr);
            if (score.compareTo(BigDecimal.ZERO) < 0 || score.compareTo(new BigDecimal("100")) > 0) {
                request.setAttribute("error", "成绩必须在0-100之间");
                request.getRequestDispatcher("/pages/admin/defense-score.jsp").forward(request, response);
                return;
            }

            defenseDAO.updateScore(Integer.parseInt(defenseIdStr), score, comment);
            response.sendRedirect(request.getContextPath() + "/defense/list?success=成绩录入成功");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "录入失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/admin/defense-score.jsp").forward(request, response);
        }
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("========== DefenseServlet.handleDelete ==========");
        String defenseIdStr = request.getParameter("id");
        System.out.println("答辩ID参数: " + defenseIdStr);

        if (defenseIdStr == null || defenseIdStr.isEmpty()) {
            System.out.println("错误：答辩ID参数为空");
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            int defenseId = Integer.parseInt(defenseIdStr);
            System.out.println("删除答辩ID: " + defenseId);

            // 先查询是否存在
            Defense defense = defenseDAO.findById(defenseId);
            if (defense == null) {
                System.out.println("警告：答辩记录不存在，ID=" + defenseId);
            } else {
                System.out.println("准备删除的答辩: " + defense);
            }

            defenseDAO.delete(defenseId);
            System.out.println("删除成功，ID=" + defenseId);
            response.sendRedirect(request.getContextPath() + "/defense/list?success=删除成功");
        } catch (NumberFormatException e) {
            System.out.println("错误：答辩ID格式不正确 - " + defenseIdStr);
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常消息: " + e.getMessage());
            e.printStackTrace(System.out);
            response.sendRedirect(request.getContextPath() + "/defense/list?error=ID格式不正确");
        } catch (Exception e) {
            System.out.println("========== DefenseServlet.handleDelete 错误 ==========");
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常消息: " + e.getMessage());
            e.printStackTrace(System.out);
            response.sendRedirect(request.getContextPath() + "/defense/list?error=" + e.getMessage());
        }
    }
}
