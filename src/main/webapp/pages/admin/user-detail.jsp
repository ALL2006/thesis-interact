<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>用户详情 - 毕业设计课题管理系统</title>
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
        .detail-row { display: flex; padding: 15px 0; border-bottom: 1px solid #eee; }
        .detail-label { width: 150px; font-weight: 500; color: #666; }
        .detail-value { flex: 1; color: #333; }
        .badge { display: inline-block; padding: 4px 12px; border-radius: 20px; font-size: 12px; font-weight: 500; }
        .badge-admin { background: #d4edda; color: #155724; }
        .badge-teacher { background: #cce5ff; color: #004085; }
        .badge-student { background: #e2e3e5; color: #383d41; }
        .btn { padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 14px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-secondary { background: #6c757d; color: white; }
        .btn-danger { background: #dc3545; color: white; }
    </style>
</head>
<body>
    <div class="header">
        <h1>用户详情</h1>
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
                <h2>用户详情</h2>
                <a href="${pageContext.request.contextPath}/user/list" class="btn btn-secondary">返回列表</a>
            </div>

            <div class="card">
                <div class="detail-row">
                    <div class="detail-label">用户ID：</div>
                    <div class="detail-value">${user.userId}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">用户名：</div>
                    <div class="detail-value">${user.username}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">真实姓名：</div>
                    <div class="detail-value"><strong>${user.realName}</strong></div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">角色：</div>
                    <div class="detail-value">
                        <span class="badge badge-${user.role}">
                            ${user.role == 'admin' ? '管理员' : user.role == 'teacher' ? '教师' : '学生'}
                        </span>
                    </div>
                </div>
                <c:if test="${not empty user.major}">
                    <div class="detail-row">
                        <div class="detail-label">专业：</div>
                        <div class="detail-value">${user.major}</div>
                    </div>
                </c:if>
                <c:if test="${not empty user.className}">
                    <div class="detail-row">
                        <div class="detail-label">班级：</div>
                        <div class="detail-value">${user.className}</div>
                    </div>
                </c:if>
                <c:if test="${not empty user.phone}">
                    <div class="detail-row">
                        <div class="detail-label">电话：</div>
                        <div class="detail-value">${user.phone}</div>
                    </div>
                </c:if>
                <c:if test="${not empty user.email}">
                    <div class="detail-row">
                        <div class="detail-label">邮箱：</div>
                        <div class="detail-value">${user.email}</div>
                    </div>
                </c:if>
                <c:if test="${not empty user.createTime}">
                    <div class="detail-row">
                        <div class="detail-label">注册时间：</div>
                        <div class="detail-value">${user.createTime}</div>
                    </div>
                </c:if>

                <div style="margin-top: 30px; padding-top: 20px; border-top: 1px solid #eee;">
                    <a href="${pageContext.request.contextPath}/user/edit?id=${user.userId}" class="btn btn-primary">编辑用户</a>
                    <form method="POST" action="${pageContext.request.contextPath}/user/delete?id=${user.userId}" style="display: inline;" onsubmit="return confirm('确定要删除该用户吗？');">
                        <button type="submit" class="btn btn-danger">删除用户</button>
                    </form>
                    <a href="${pageContext.request.contextPath}/user/list" class="btn btn-secondary">返回列表</a>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
