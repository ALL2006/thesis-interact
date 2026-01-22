package com.graduation.servlet;

import com.graduation.dao.ForumPostDAO;
import com.graduation.dao.ProjectDAO;
import com.graduation.model.ForumPost;
import com.graduation.model.Project;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * 论坛帖子Servlet
 */
public class ForumPostServlet extends HttpServlet {

    private ForumPostDAO forumPostDAO = new ForumPostDAO();
    private ProjectDAO projectDAO = new ProjectDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pathInfo = request.getPathInfo();
        if (pathInfo == null) pathInfo = "";

        switch (pathInfo) {
            case "/list":
                handleList(request, response);
                break;
            case "/thread":
                handleThread(request, response);
                break;
            case "/add":
                showAddForm(request, response);
                break;
            case "/edit":
                showEditForm(request, response);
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
            case "/add":
                handleAdd(request, response);
                break;
            case "/reply":
                handleReply(request, response);
                break;
            case "/edit":
                handleEdit(request, response);
                break;
            case "/delete":
                handleDelete(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    /**
     * 显示课题论坛列表
     */
    private void handleList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String projectIdStr = request.getParameter("projectId");
        if (projectIdStr == null || projectIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "projectId required");
            return;
        }

        try {
            Integer projectId = Integer.parseInt(projectIdStr);

            // 验证课题是否存在
            Project project = projectDAO.findById(projectId);
            if (project == null) {
                request.setAttribute("error", "课题不存在");
                request.getRequestDispatcher("/pages/error/404.jsp").forward(request, response);
                return;
            }

            // 获取所有主帖
            List<ForumPost> posts = forumPostDAO.findByProjectId(projectId);

            // 添加回复数
            for (ForumPost post : posts) {
                int replyCount = forumPostDAO.countReplies(post.getPostId());
                post.setReplyCount(replyCount);
            }

            request.setAttribute("project", project);
            request.setAttribute("posts", posts);
            request.getRequestDispatcher("/pages/common/forum-list.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 显示帖子详情及回复
     */
    private void handleThread(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String postIdStr = request.getParameter("postId");
        if (postIdStr == null || postIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "postId required");
            return;
        }

        try {
            Integer postId = Integer.parseInt(postIdStr);

            // 获取主帖
            ForumPost mainPost = forumPostDAO.findById(postId);
            if (mainPost == null) {
                request.setAttribute("error", "帖子不存在");
                request.getRequestDispatcher("/pages/error/404.jsp").forward(request, response);
                return;
            }

            // 获取回复
            List<ForumPost> replies = forumPostDAO.findRepliesByParentId(postId);

            request.setAttribute("mainPost", mainPost);
            request.setAttribute("replies", replies);
            request.getRequestDispatcher("/pages/common/forum-thread.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 显示发帖表单
     */
    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String projectIdStr = request.getParameter("projectId");
        if (projectIdStr == null || projectIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Project project = projectDAO.findById(Integer.parseInt(projectIdStr));
            request.setAttribute("project", project);
            request.getRequestDispatcher("/pages/common/forum-add.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 显示编辑表单
     */
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String postIdStr = request.getParameter("postId");
        if (postIdStr == null || postIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            ForumPost post = forumPostDAO.findById(Integer.parseInt(postIdStr));
            if (post == null) {
                request.setAttribute("error", "帖子不存在");
                request.getRequestDispatcher("/pages/error/404.jsp").forward(request, response);
                return;
            }

            // 检查权限：只有发帖人可以编辑
            if (!userId.equals(post.getUserId()) && !"admin".equals(userRole)) {
                request.setAttribute("error", "没有权限编辑此帖子");
                request.getRequestDispatcher("/pages/error/403.jsp").forward(request, response);
                return;
            }

            request.setAttribute("post", post);
            request.getRequestDispatcher("/pages/common/forum-edit.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 处理发帖
     */
    private void handleAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String projectIdStr = request.getParameter("projectId");
        if (projectIdStr == null || projectIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        ForumPost post = new ForumPost();
        post.setProjectId(Integer.parseInt(projectIdStr));
        post.setUserId(userId);
        post.setTitle(request.getParameter("title"));
        post.setContent(request.getParameter("content"));
        post.setParentId(null);

        try {
            forumPostDAO.insert(post);
            response.sendRedirect(request.getContextPath() + "/forum/list?projectId=" + projectIdStr + "&success=发布成功");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "发布失败：" + e.getMessage());
            showAddForm(request, response);
        }
    }

    /**
     * 处理回复
     */
    private void handleReply(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String parentIdStr = request.getParameter("parentId");
        String projectIdStr = request.getParameter("projectId");

        if (parentIdStr == null || projectIdStr == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        ForumPost reply = new ForumPost();
        reply.setProjectId(Integer.parseInt(projectIdStr));
        reply.setUserId(userId);
        reply.setTitle("回复: " + request.getParameter("title"));
        reply.setContent(request.getParameter("content"));
        reply.setParentId(Integer.parseInt(parentIdStr));

        try {
            forumPostDAO.insert(reply);
            response.sendRedirect(request.getContextPath() + "/forum/thread?postId=" + parentIdStr + "&success=回复成功");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/forum/thread?postId=" + parentIdStr + "&error=" + e.getMessage());
        }
    }

    /**
     * 处理编辑
     */
    private void handleEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String postIdStr = request.getParameter("postId");
        if (postIdStr == null || postIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            ForumPost post = forumPostDAO.findById(Integer.parseInt(postIdStr));

            // 检查权限
            if (!userId.equals(post.getUserId()) && !"admin".equals(userRole)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "没有权限编辑此帖子");
                return;
            }

            post.setTitle(request.getParameter("title"));
            post.setContent(request.getParameter("content"));

            forumPostDAO.update(post);
            response.sendRedirect(request.getContextPath() + "/forum/thread?postId=" + postIdStr + "&success=更新成功");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "更新失败：" + e.getMessage());
            showEditForm(request, response);
        }
    }

    /**
     * 处理删除
     */
    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String postIdStr = request.getParameter("postId");
        if (postIdStr == null || postIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            ForumPost post = forumPostDAO.findById(Integer.parseInt(postIdStr));

            // 检查权限
            if (!userId.equals(post.getUserId()) && !"admin".equals(userRole)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "没有权限删除此帖子");
                return;
            }

            forumPostDAO.delete(Integer.parseInt(postIdStr));

            String redirectUrl = post.getParentId() == null
                ? "/forum/list?projectId=" + post.getProjectId() + "&success=删除成功"
                : "/forum/thread?postId=" + post.getParentId() + "&success=删除成功";

            response.sendRedirect(request.getContextPath() + redirectUrl);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/forum/list?error=" + e.getMessage());
        }
    }
}
