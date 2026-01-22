<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>编辑用户 - 毕业设计课题管理系统</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: #f5f5f5; }
        .header { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 20px 30px; display: flex; justify-content: space-between; align-items: center; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        .header h1 { font-size: 24px; }
        .user-info { display: flex; align-items: center; gap: 20px; }
        .user-info span { font-size: 14px; }
        .user-info a { color: white; text-decoration: none; padding: 8px 20px; background: rgba(255,255,255,0.2); border-radius: 5px; }
        .container { display: flex; min-height: calc(100vh - 80px); }
        .sidebar { width: 250px; background: white; padding: 20px 0; box-shadow: 2px 0 10px rgba(0,0,0,0.05); }
        .sidebar a { display: block; padding: 15px 30px; color: #333; text-decoration: none; transition: background 0.3s; }
        .sidebar a:hover, .sidebar a.active { background: #f0f0f0; border-left: 4px solid #667eea; }
        .main-content { flex: 1; padding: 30px; }
        .page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        .page-header h2 { color: #333; font-size: 24px; }
        .card { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.05); }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; margin-bottom: 8px; color: #333; font-weight: 500; }
        .form-group input, .form-group select {
            width: 100%; padding: 10px 15px; border: 1px solid #ddd; border-radius: 5px; font-size: 14px;
        }
        .form-group input:focus, .form-group select:focus {
            outline: none; border-color: #667eea;
        }
        .form-group input[readonly] { background: #f5f5f5; }
        .form-row { display: flex; gap: 20px; }
        .form-row .form-group { flex: 1; }
        .btn { padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 14px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-secondary { background: #6c757d; color: white; }
        .alert { padding: 12px 20px; border-radius: 5px; margin-bottom: 20px; }
        .alert-danger { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        .required::after { content: " *"; color: #dc3545; }
    </style>
</head>
<body>
    <div class="header">
        <h1>编辑用户</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <a href="${pageContext.request.contextPath}/pages/admin/index.jsp">系统首页</a>
            <a href="${pageContext.request.contextPath}/user/list" class="active">用户管理</a>
            <a href="${pageContext.request.contextPath}/project/list">课题管理</a>
            <a href="${pageContext.request.contextPath}/selection/list">选题管理</a>
            <a href="${pageContext.request.contextPath}/defense/list">答辩管理</a>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>编辑用户</h2>
                <a href="${pageContext.request.contextPath}/user/list" class="btn btn-secondary">返回列表</a>
            </div>

            <div class="card">
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>

                <form method="POST" action="${pageContext.request.contextPath}/user/edit">
                    <input type="hidden" name="userId" value="${user.userId}">

                    <div class="form-row">
                        <div class="form-group">
                            <label>用户ID</label>
                            <input type="text" value="${user.userId}" readonly>
                        </div>
                        <div class="form-group">
                            <label>用户名</label>
                            <input type="text" value="${user.username}" readonly>
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="realName" class="required">真实姓名</label>
                        <input type="text" id="realName" name="realName" required value="${user.realName}" placeholder="请输入真实姓名">
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label for="role" class="required">角色</label>
                            <select id="role" name="role" required>
                                <option value="admin" ${user.role == 'admin' ? 'selected' : ''}>管理员</option>
                                <option value="teacher" ${user.role == 'teacher' ? 'selected' : ''}>教师</option>
                                <option value="student" ${user.role == 'student' ? 'selected' : ''}>学生</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label for="major">专业</label>
                            <input type="text" id="major" name="major" value="${user.major}" placeholder="请输入专业">
                        </div>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label for="className">班级</label>
                            <input type="text" id="className" name="className" value="${user.className}" placeholder="请输入班级">
                        </div>
                        <div class="form-group">
                            <label for="phone">电话</label>
                            <input type="text" id="phone" name="phone" value="${user.phone}" placeholder="请输入电话号码">
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="email">邮箱</label>
                        <input type="email" id="email" name="email" value="${user.email}" placeholder="请输入邮箱地址">
                    </div>

                    <div style="margin-top: 30px;">
                        <button type="submit" class="btn btn-primary">保存修改</button>
                        <a href="${pageContext.request.contextPath}/user/list" class="btn btn-secondary">取消</a>
                    </div>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
