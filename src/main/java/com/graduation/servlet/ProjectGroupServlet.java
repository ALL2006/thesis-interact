package com.graduation.servlet;

import com.graduation.dao.GroupMemberDAO;
import com.graduation.dao.ProjectGroupDAO;
import com.graduation.model.GroupMember;
import com.graduation.model.ProjectGroup;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * 项目小组Servlet
 */
public class ProjectGroupServlet extends HttpServlet {

    private ProjectGroupDAO projectGroupDAO = new ProjectGroupDAO();
    private GroupMemberDAO groupMemberDAO = new GroupMemberDAO();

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
                handleMyGroups(request, response);
                break;
            case "/detail":
                handleDetail(request, response);
                break;
            case "/create":
                showCreateForm(request, response);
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
            case "/create":
                handleCreate(request, response);
                break;
            case "/join":
                handleJoin(request, response);
                break;
            case "/leave":
                handleLeave(request, response);
                break;
            case "/edit":
                handleEdit(request, response);
                break;
            case "/delete":
                handleDelete(request, response);
                break;
            case "/removeMember":
                handleRemoveMember(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    /**
     * 显示所有小组列表
     */
    private void handleList(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<ProjectGroup> groups = projectGroupDAO.findAll();
            request.setAttribute("groups", groups);
            request.getRequestDispatcher("/pages/student/group-list.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 显示我的小组
     */
    private void handleMyGroups(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        if (!"student".equals(userRole)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有学生可以查看小组");
            return;
        }

        try {
            List<ProjectGroup> myGroups = projectGroupDAO.findByStudentId(userId);
            request.setAttribute("groups", myGroups);
            request.getRequestDispatcher("/pages/student/group-my.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 显示小组详情
     */
    private void handleDetail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String groupIdStr = request.getParameter("groupId");
        if (groupIdStr == null || groupIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "groupId required");
            return;
        }

        try {
            Integer groupId = Integer.parseInt(groupIdStr);

            // 获取小组信息
            ProjectGroup group = projectGroupDAO.findById(groupId);
            if (group == null) {
                request.setAttribute("error", "小组不存在");
                request.getRequestDispatcher("/pages/error/404.jsp").forward(request, response);
                return;
            }

            // 获取小组成员
            List<GroupMember> members = groupMemberDAO.findByGroupId(groupId);

            request.setAttribute("group", group);
            request.setAttribute("members", members);
            request.getRequestDispatcher("/pages/student/group-detail.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 显示创建小组表单
     */
    private void showCreateForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        if (!"student".equals(userRole)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有学生可以创建小组");
            return;
        }

        request.getRequestDispatcher("/pages/student/group-create.jsp").forward(request, response);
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

        String groupIdStr = request.getParameter("groupId");
        if (groupIdStr == null || groupIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            ProjectGroup group = projectGroupDAO.findById(Integer.parseInt(groupIdStr));

            // 检查权限：只有组长可以编辑
            if (!userId.equals(group.getLeaderId()) && !"admin".equals(userRole)) {
                request.setAttribute("error", "只有组长可以编辑小组信息");
                request.getRequestDispatcher("/pages/error/403.jsp").forward(request, response);
                return;
            }

            request.setAttribute("group", group);
            request.getRequestDispatcher("/pages/student/group-edit.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "加载失败：" + e.getMessage());
            request.getRequestDispatcher("/pages/error/500.jsp").forward(request, response);
        }
    }

    /**
     * 处理创建小组
     */
    private void handleCreate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        ProjectGroup group = new ProjectGroup();
        group.setProjectId(Integer.parseInt(request.getParameter("projectId")));
        group.setLeaderId(userId);
        group.setGroupName(request.getParameter("groupName"));
        group.setMaxMembers(Integer.parseInt(request.getParameter("maxMembers")));
        group.setDescription(request.getParameter("description"));

        try {
            // 创建小组
            int groupId = projectGroupDAO.insert(group);

            // 自动将组长添加为成员
            GroupMember leaderMember = new GroupMember();
            leaderMember.setGroupId(groupId);
            leaderMember.setStudentId(userId);
            leaderMember.setRole("leader");
            groupMemberDAO.insert(leaderMember);

            response.sendRedirect(request.getContextPath() + "/group/my?success=创建成功");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "创建失败：" + e.getMessage());
            showCreateForm(request, response);
        }
    }

    /**
     * 处理加入小组
     */
    private void handleJoin(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String groupIdStr = request.getParameter("groupId");
        if (groupIdStr == null || groupIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Integer groupId = Integer.parseInt(groupIdStr);

            // 检查小组是否存在
            ProjectGroup group = projectGroupDAO.findById(groupId);
            if (group == null) {
                response.sendRedirect(request.getContextPath() + "/group/list?error=小组不存在");
                return;
            }

            // 检查小组是否已满
            if (group.isFull()) {
                response.sendRedirect(request.getContextPath() + "/group/list?error=小组已满");
                return;
            }

            // 检查是否已是成员
            if (groupMemberDAO.isMemberOfGroup(userId, groupId)) {
                response.sendRedirect(request.getContextPath() + "/group/list?error=您已是该小组成员");
                return;
            }

            // 添加成员
            GroupMember member = new GroupMember();
            member.setGroupId(groupId);
            member.setStudentId(userId);
            member.setRole("member");
            groupMemberDAO.insert(member);

            response.sendRedirect(request.getContextPath() + "/group/my?success=加入成功");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/group/list?error=" + e.getMessage());
        }
    }

    /**
     * 处理退出小组
     */
    private void handleLeave(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String groupIdStr = request.getParameter("groupId");
        if (groupIdStr == null || groupIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Integer groupId = Integer.parseInt(groupIdStr);

            // 组长不能退出小组
            ProjectGroup group = projectGroupDAO.findById(groupId);
            if (userId.equals(group.getLeaderId())) {
                response.sendRedirect(request.getContextPath() + "/group/my?error=组长不能退出小组，请先转让组长或删除小组");
                return;
            }

            // 删除成员记录
            groupMemberDAO.deleteByStudentAndGroup(userId, groupId);

            response.sendRedirect(request.getContextPath() + "/group/my?success=已退出小组");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/group/my?error=" + e.getMessage());
        }
    }

    /**
     * 处理编辑小组
     */
    private void handleEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String groupIdStr = request.getParameter("groupId");
        if (groupIdStr == null || groupIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Integer groupId = Integer.parseInt(groupIdStr);
            ProjectGroup group = projectGroupDAO.findById(groupId);

            // 检查权限
            if (!userId.equals(group.getLeaderId()) && !"admin".equals(userRole)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有组长可以编辑小组信息");
                return;
            }

            group.setGroupName(request.getParameter("groupName"));
            group.setMaxMembers(Integer.parseInt(request.getParameter("maxMembers")));
            group.setDescription(request.getParameter("description"));

            projectGroupDAO.update(group);
            response.sendRedirect(request.getContextPath() + "/group/detail?groupId=" + groupId + "&success=更新成功");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "更新失败：" + e.getMessage());
            showEditForm(request, response);
        }
    }

    /**
     * 处理删除小组
     */
    private void handleDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String groupIdStr = request.getParameter("groupId");
        if (groupIdStr == null || groupIdStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Integer groupId = Integer.parseInt(groupIdStr);
            ProjectGroup group = projectGroupDAO.findById(groupId);

            // 检查权限
            if (!userId.equals(group.getLeaderId()) && !"admin".equals(userRole)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有组长或管理员可以删除小组");
                return;
            }

            projectGroupDAO.delete(groupId);
            response.sendRedirect(request.getContextPath() + "/group/my?success=删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/group/my?error=" + e.getMessage());
        }
    }

    /**
     * 处理移除成员
     */
    private void handleRemoveMember(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        String userRole = (String) request.getSession().getAttribute("role");

        if (userId == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        String gmIdStr = request.getParameter("gmId");
        String groupIdStr = request.getParameter("groupId");

        if (gmIdStr == null || groupIdStr == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        try {
            Integer groupId = Integer.parseInt(groupIdStr);
            ProjectGroup group = projectGroupDAO.findById(groupId);

            // 检查权限：只有组长可以移除成员
            if (!userId.equals(group.getLeaderId()) && !"admin".equals(userRole)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "只有组长可以移除成员");
                return;
            }

            groupMemberDAO.delete(Integer.parseInt(gmIdStr));
            response.sendRedirect(request.getContextPath() + "/group/detail?groupId=" + groupId + "&success=移除成功");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/group/detail?groupId=" + groupIdStr + "&error=" + e.getMessage());
        }
    }
}
