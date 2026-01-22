package com.graduation.servlet;

import com.graduation.dao.ProjectDAO;
import com.graduation.dao.SelectionDAO;
import com.graduation.model.Project;
import com.graduation.model.Selection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 课题管理Servlet
 */
public class ProjectServlet extends HttpServlet {

    private ProjectDAO projectDAO = new ProjectDAO();
    private SelectionDAO selectionDAO = new SelectionDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        String requestURI = request.getRequestURI();
        String queryString = request.getQueryString();
        System.out.println("========== ProjectServlet.doGet ==========");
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
            case "/add":
                request.getRequestDispatcher("/pages/teacher/project-add.jsp").forward(request, response);
                break;
            case "/edit":
                showEditForm(request, response);
                break;
            default:
                System.out.println("========== 404 NOT FOUND ==========");
                System.out.println("未匹配的路径: [" + pathInfo + "]");
                System.out.println("可用路径: /list, /detail, /add, /edit");
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        String requestURI = request.getRequestURI();
        String queryString = request.getQueryString();
        System.out.println("========== ProjectServlet.doPost ==========");
        System.out.println("请求URI: " + requestURI);
        System.out.println("PathInfo: [" + pathInfo + "]");
        System.out.println("QueryString: " + queryString);

        if (pathInfo == null) pathInfo = "";

        switch (pathInfo) {
            case "/add":
                handleAdd(request, response);
                break;
            case "/edit":
                handleEdit(request, response);
                break;
            case "/delete":
                handleDelete(request, response);
                break;
            case "/publish":
                handlePublish(request, response);
                break;
            case "/close":
                handleClose(request, response);
                break;
            default:
                System.out.println("========== 404 NOT FOUND ==========");
                System.out.println("未匹配的路径: [" + pathInfo + "]");
                System.out.println("可用路径: /add, /edit, /delete, /publish, /close");
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void handleList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("========== ProjectServlet.handleList ==========");
        try {
            List<Project> projects;

            String teacherIdStr = request.getParameter("teacherId");
            String status = request.getParameter("status");
            String category = request.getParameter("category");
            String pageStr = request.getParameter("page");
            String pageSizeStr = request.getParameter("pageSize");

            int page = pageStr != null ? Integer.parseInt(pageStr) : 1;
            int pageSize = pageSizeStr != null ? Integer.parseInt(pageSizeStr) : 10;

            String userRole = (String) request.getSession().getAttribute("role");
            System.out.println("角色: " + userRole);
            System.out.println("教师ID参数: " + teacherIdStr);
            System.out.println("状态参数: " + status);

            if (teacherIdStr != null && !teacherIdStr.isEmpty()) {
                // 教师查看自己的课题
                System.out.println("查询教师课题...");
                projects = projectDAO.findByTeacherId(Integer.parseInt(teacherIdStr));
            } else if ("published".equals(status)) {
                // 学生查看已发布的可选题
                System.out.println("查询已发布课题...");
                projects = projectDAO.findAvailable();
            } else {
                // 管理员查看所有课题
                System.out.println("查询所有课题（分页）...");
                projects = projectDAO.findByPage(page, pageSize);
            }

            System.out.println("查询到 " + projects.size() + " 条课题记录");
            request.setAttribute("projects", projects);
            request.setAttribute("page", page);
            request.setAttribute("pageSize", pageSize);

            // 根据角色跳转到不同页面
            System.out.println("准备跳转到: " + userRole + " 的课题列表页面");
            if ("admin".equals(userRole)) {
                request.getRequestDispatcher("/pages/admin/project-list.jsp").forward(request, response);
            } else if ("teacher".equals(userRole)) {
                request.getRequestDispatcher("/pages/teacher/project-list.jsp").forward(request, response);
            } else {
                request.getRequestDispatcher("/pages/student/project-list.jsp").forward(request, response);
            }
        } catch (Exception e) {
            System.out.println("========== ProjectServlet 错误 ==========");
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常消息: " + e.getMessage());
            e.printStackTrace(System.out);
            request.setAttribute("error", "查询失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    private void handleDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("========== ProjectServlet.handleDetail ==========");
        String projectIdStr = request.getParameter("id");
        System.out.println("课题ID参数: " + projectIdStr);

        if (projectIdStr == null || projectIdStr.isEmpty()) {
            System.out.println("错误：课题ID参数为空");
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            int projectId = Integer.parseInt(projectIdStr);
            System.out.println("查询课题ID: " + projectId);

            Project project = projectDAO.findById(projectId);
            if (project == null) {
                System.out.println("错误：课题记录不存在，ID=" + projectId);
                request.setAttribute("error", "课题不存在");
                request.getRequestDispatcher("/pages/error/404.jsp").forward(request, response);
                return;
            }

            System.out.println("查询成功，课题信息: " + project);
            request.setAttribute("project", project);
            request.getRequestDispatcher("/pages/common/project-detail.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            System.out.println("错误：课题ID格式不正确 - " + projectIdStr);
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常消息: " + e.getMessage());
            e.printStackTrace(System.out);
            request.setAttribute("error", "课题ID格式不正确");
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        } catch (Exception e) {
            System.out.println("========== ProjectServlet.handleDetail 错误 ==========");
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常消息: " + e.getMessage());
            e.printStackTrace(System.out);
            request.setAttribute("error", "查询失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String projectIdStr = request.getParameter("id");
        if (projectIdStr == null || projectIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Project project = projectDAO.findById(Integer.parseInt(projectIdStr));
            if (project == null) {
                request.setAttribute("error", "课题不存在");
                request.getRequestDispatcher("/pages/error/404.jsp").forward(request, response);
                return;
            }

            request.setAttribute("project", project);
            request.getRequestDispatcher("/pages/teacher/project-edit.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "查询失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    private void handleAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer teacherId = (Integer) request.getSession().getAttribute("userId");
        if (teacherId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        Project project = new Project();
        project.setTitle(request.getParameter("title"));
        project.setDescription(request.getParameter("description"));
        project.setTeacherId(teacherId);
        project.setCategory(request.getParameter("category"));
        project.setDifficulty(request.getParameter("difficulty"));
        project.setMaxStudents(Integer.parseInt(request.getParameter("maxStudents")));
        project.setStatus("draft");

        try {
            projectDAO.insert(project);
            response.sendRedirect(request.getContextPath() + "/project/list?teacherId=" + teacherId + "&success=发布成功");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "发布失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/teacher/project-add.jsp").forward(request, response);
        }
    }

    private void handleEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String projectIdStr = request.getParameter("projectId");
        if (projectIdStr == null || projectIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Project project = projectDAO.findById(Integer.parseInt(projectIdStr));
            if (project == null) {
                request.setAttribute("error", "课题不存在");
                request.getRequestDispatcher("/pages/error/404.jsp").forward(request, response);
                return;
            }

            project.setTitle(request.getParameter("title"));
            project.setDescription(request.getParameter("description"));
            project.setCategory(request.getParameter("category"));
            project.setDifficulty(request.getParameter("difficulty"));
            project.setMaxStudents(Integer.parseInt(request.getParameter("maxStudents")));

            projectDAO.update(project);
            response.sendRedirect(request.getContextPath() + "/project/list?teacherId=" + project.getTeacherId() + "&success=更新成功");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "更新失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/teacher/project-edit.jsp").forward(request, response);
        }
    }

    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("========== ProjectServlet.handleDelete ==========");
        String projectIdStr = request.getParameter("id");
        System.out.println("课题ID参数: " + projectIdStr);

        if (projectIdStr == null || projectIdStr.isEmpty()) {
            System.out.println("错误：课题ID参数为空");
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            int projectId = Integer.parseInt(projectIdStr);
            System.out.println("删除课题ID: " + projectId);

            // 先查询是否存在
            Project project = projectDAO.findById(projectId);
            if (project == null) {
                System.out.println("警告：课题记录不存在，ID=" + projectId);
            } else {
                System.out.println("准备删除的课题: " + project);
            }

            projectDAO.delete(projectId);
            System.out.println("删除成功，ID=" + projectId);
            response.sendRedirect(request.getContextPath() + "/project/list?success=删除成功");
        } catch (NumberFormatException e) {
            System.out.println("错误：课题ID格式不正确 - " + projectIdStr);
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常消息: " + e.getMessage());
            e.printStackTrace(System.out);
            response.sendRedirect(request.getContextPath() + "/project/list?error=ID格式不正确");
        } catch (Exception e) {
            System.out.println("========== ProjectServlet.handleDelete 错误 ==========");
            System.out.println("异常类型: " + e.getClass().getName());
            System.out.println("异常消息: " + e.getMessage());
            e.printStackTrace(System.out);
            response.sendRedirect(request.getContextPath() + "/project/list?error=" + e.getMessage());
        }
    }

    private void handlePublish(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String projectIdStr = request.getParameter("id");
        if (projectIdStr == null || projectIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            projectDAO.updateStatus(Integer.parseInt(projectIdStr), "published");
            response.sendRedirect(request.getContextPath() + "/project/list?success=发布成功");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/project/list?error=" + e.getMessage());
        }
    }

    private void handleClose(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String projectIdStr = request.getParameter("id");
        if (projectIdStr == null || projectIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            projectDAO.updateStatus(Integer.parseInt(projectIdStr), "closed");
            response.sendRedirect(request.getContextPath() + "/project/list?success=关闭成功");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/project/list?error=" + e.getMessage());
        }
    }
}
