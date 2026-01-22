<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>课题讨论区 - 毕业设计课题管理系统</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f5f5f5;
        }

        .header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 20px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        .header h1 {
            font-size: 24px;
        }

        .user-info {
            display: flex;
            align-items: center;
            gap: 20px;
        }

        .user-info a {
            color: white;
            text-decoration: none;
            padding: 8px 20px;
            background: rgba(255,255,255,0.2);
            border-radius: 5px;
        }

        .container {
            max-width: 1200px;
            margin: 30px auto;
            padding: 0 20px;
        }

        .breadcrumb {
            margin-bottom: 20px;
            color: #666;
        }

        .breadcrumb a {
            color: #667eea;
            text-decoration: none;
        }

        .action-bar {
            background: white;
            padding: 20px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.05);
            margin-bottom: 20px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .project-info h2 {
            color: #333;
            margin-bottom: 5px;
        }

        .project-info p {
            color: #666;
            font-size: 14px;
        }

        .btn {
            display: inline-block;
            padding: 10px 20px;
            background: #667eea;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            border: none;
            cursor: pointer;
        }

        .btn:hover {
            background: #5568d3;
        }

        .btn-secondary {
            background: #6c757d;
        }

        .btn-secondary:hover {
            background: #5a6268;
        }

        .post-list {
            background: white;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.05);
            overflow: hidden;
        }

        .post-item {
            padding: 20px;
            border-bottom: 1px solid #eee;
            cursor: pointer;
            transition: background 0.2s;
        }

        .post-item:hover {
            background: #f8f9fa;
        }

        .post-item:last-child {
            border-bottom: none;
        }

        .post-header {
            display: flex;
            justify-content: space-between;
            align-items: flex-start;
            margin-bottom: 10px;
        }

        .post-title {
            font-size: 18px;
            font-weight: 600;
            color: #333;
        }

        .post-title a {
            color: #333;
            text-decoration: none;
        }

        .post-title a:hover {
            color: #667eea;
        }

        .post-meta {
            display: flex;
            gap: 15px;
            color: #999;
            font-size: 14px;
            margin-top: 10px;
        }

        .post-meta span {
            display: flex;
            align-items: center;
            gap: 5px;
        }

        .badge {
            display: inline-block;
            padding: 4px 12px;
            border-radius: 20px;
            font-size: 12px;
            background: #e9ecef;
            color: #495057;
        }

        .badge-reply {
            background: #d1ecf1;
            color: #0c5460;
        }

        .empty-state {
            text-align: center;
            padding: 60px 20px;
            color: #999;
        }

        .empty-state-icon {
            font-size: 48px;
            margin-bottom: 20px;
        }

        .alert {
            padding: 15px 20px;
            border-radius: 10px;
            margin-bottom: 20px;
        }

        .alert-success {
            background: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }

        .alert-error {
            background: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
    </style>
</head>
<body>
    <div class="header">
        <h1>毕业设计课题管理系统</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="breadcrumb">
            <a href="${pageContext.request.contextPath}/pages/student/index.jsp">首页</a>
            &gt; 课题讨论区
        </div>

        <c:if test="${not empty param.success}">
            <div class="alert alert-success">${param.success}</div>
        </c:if>

        <c:if test="${not empty param.error}">
            <div class="alert alert-error">${param.error}</div>
        </c:if>

        <div class="action-bar">
            <div class="project-info">
                <h2>${project.title}</h2>
                <p>课题讨论区 - 师生交流互动平台</p>
            </div>
            <a href="${pageContext.request.contextPath}/forum/add?projectId=${project.projectId}" class="btn">发起新讨论</a>
        </div>

        <c:if test="${empty posts}">
            <div class="post-list">
                <div class="empty-state">
                    <div class="empty-state-icon">💬</div>
                    <h3>暂无讨论</h3>
                    <p>成为第一个发起讨论的人吧！</p>
                </div>
            </div>
        </c:if>

        <c:if test="${not empty posts}">
            <div class="post-list">
                <c:forEach var="post" items="${posts}">
                    <div class="post-item" onclick="location.href='${pageContext.request.contextPath}/forum/thread?postId=${post.postId}'">
                        <div class="post-header">
                            <div class="post-title">
                                <a href="${pageContext.request.contextPath}/forum/thread?postId=${post.postId}">${post.title}</a>
                            </div>
                            <c:if test="${post.replyCount > 0}">
                                <span class="badge badge-reply">${post.replyCount} 回复</span>
                            </c:if>
                        </div>
                        <div class="post-meta">
                            <span>👤 ${post.userName}</span>
                            <span>🕒 <fmt:formatDate value="${post.createTime}" pattern="yyyy-MM-dd HH:mm"/></span>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:if>

        <div style="margin-top: 20px; text-align: center;">
            <a href="${pageContext.request.contextPath}/pages/student/index.jsp" class="btn btn-secondary">返回首页</a>
        </div>
    </div>
</body>
</html>
