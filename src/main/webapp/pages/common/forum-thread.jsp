<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>帖子详情 - 毕业设计课题管理系统</title>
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
            max-width: 900px;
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

        .post-card {
            background: white;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.05);
            margin-bottom: 20px;
            overflow: hidden;
        }

        .post-header {
            padding: 20px;
            border-bottom: 1px solid #eee;
        }

        .post-title {
            font-size: 24px;
            font-weight: 600;
            color: #333;
            margin-bottom: 10px;
        }

        .post-meta {
            display: flex;
            gap: 20px;
            color: #999;
            font-size: 14px;
        }

        .post-content {
            padding: 20px;
            line-height: 1.8;
            color: #333;
            white-space: pre-wrap;
        }

        .post-footer {
            padding: 15px 20px;
            background: #f8f9fa;
            border-top: 1px solid #eee;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .post-actions {
            display: flex;
            gap: 10px;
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
            font-size: 14px;
        }

        .btn:hover {
            background: #5568d3;
        }

        .btn-sm {
            padding: 6px 12px;
            font-size: 13px;
        }

        .btn-secondary {
            background: #6c757d;
        }

        .btn-secondary:hover {
            background: #5a6268;
        }

        .btn-danger {
            background: #dc3545;
        }

        .btn-danger:hover {
            background: #c82333;
        }

        .replies-section {
            margin-top: 30px;
        }

        .replies-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 20px;
        }

        .replies-header h3 {
            color: #333;
            font-size: 18px;
        }

        .reply-card {
            background: white;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.05);
            margin-bottom: 15px;
            padding: 20px;
            border-left: 4px solid #667eea;
        }

        .reply-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 15px;
        }

        .reply-author {
            display: flex;
            align-items: center;
            gap: 10px;
        }

        .reply-author strong {
            color: #333;
        }

        .reply-time {
            color: #999;
            font-size: 14px;
        }

        .reply-content {
            line-height: 1.8;
            color: #333;
            white-space: pre-wrap;
        }

        .reply-form {
            background: white;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.05);
            padding: 20px;
            margin-top: 20px;
        }

        .form-group {
            margin-bottom: 15px;
        }

        .form-group label {
            display: block;
            margin-bottom: 5px;
            color: #333;
            font-weight: 500;
        }

        .form-control {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
            font-family: inherit;
        }

        .form-control:focus {
            outline: none;
            border-color: #667eea;
        }

        textarea.form-control {
            min-height: 120px;
            resize: vertical;
        }

        .empty-state {
            text-align: center;
            padding: 40px 20px;
            color: #999;
            background: white;
            border-radius: 10px;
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
            &gt; <a href="${pageContext.request.contextPath}/forum/list?projectId=${mainPost.projectId}">讨论区</a>
            &gt; 帖子详情
        </div>

        <c:if test="${not empty param.success}">
            <div class="alert alert-success">${param.success}</div>
        </c:if>

        <c:if test="${not empty param.error}">
            <div class="alert alert-error">${param.error}</div>
        </c:if>

        <!-- 主帖 -->
        <div class="post-card">
            <div class="post-header">
                <div class="post-title">${mainPost.title}</div>
                <div class="post-meta">
                    <span>👤 ${mainPost.userName}</span>
                    <span>🕒 <fmt:formatDate value="${mainPost.createTime}" pattern="yyyy-MM-dd HH:mm"/></span>
                </div>
            </div>
            <div class="post-content">${mainPost.content}</div>
            <div class="post-footer">
                <span>课题：${mainPost.projectName}</span>
                <div class="post-actions">
                    <c:if test="${userId == mainPost.userId || role == 'admin'}">
                        <a href="${pageContext.request.contextPath}/forum/edit?postId=${mainPost.postId}" class="btn btn-sm">编辑</a>
                        <form action="${pageContext.request.contextPath}/forum/delete" method="post" style="display: inline;" onsubmit="return confirm('确定删除此帖吗？');">
                            <input type="hidden" name="postId" value="${mainPost.postId}">
                            <button type="submit" class="btn btn-sm btn-danger">删除</button>
                        </form>
                    </c:if>
                </div>
            </div>
        </div>

        <!-- 回复区 -->
        <div class="replies-section">
            <div class="replies-header">
                <h3>回复 (${replies.size()})</h3>
            </div>

            <c:if test="${empty replies}">
                <div class="empty-state">
                    <p>暂无回复，快来参与讨论吧！</p>
                </div>
            </c:if>

            <c:if test="${not empty replies}">
                <c:forEach var="reply" items="${replies}">
                    <div class="reply-card">
                        <div class="reply-header">
                            <div class="reply-author">
                                <strong>${reply.userName}</strong>
                            </div>
                            <div class="reply-time">
                                <fmt:formatDate value="${reply.createTime}" pattern="yyyy-MM-dd HH:mm"/>
                            </div>
                        </div>
                        <div class="reply-content">${reply.content}</div>
                        <div class="post-footer" style="margin-top: 15px; padding: 10px 0; background: transparent; border: none;">
                            <c:if test="${userId == reply.userId || role == 'admin'}">
                                <form action="${pageContext.request.contextPath}/forum/delete" method="post" style="display: inline;" onsubmit="return confirm('确定删除此回复吗？');">
                                    <input type="hidden" name="postId" value="${reply.postId}">
                                    <button type="submit" class="btn btn-sm btn-danger">删除</button>
                                </form>
                            </c:if>
                        </div>
                    </div>
                </c:forEach>
            </c:if>
        </div>

        <!-- 回复表单 -->
        <div class="reply-form">
            <h3 style="margin-bottom: 15px;">发表回复</h3>
            <form action="${pageContext.request.contextPath}/forum/reply" method="post">
                <input type="hidden" name="parentId" value="${mainPost.postId}">
                <input type="hidden" name="projectId" value="${mainPost.projectId}">
                <div class="form-group">
                    <label>回复内容</label>
                    <textarea name="content" class="form-control" placeholder="请输入回复内容..." required></textarea>
                </div>
                <button type="submit" class="btn">发表回复</button>
            </form>
        </div>

        <div style="margin-top: 20px;">
            <a href="${pageContext.request.contextPath}/forum/list?projectId=${mainPost.projectId}" class="btn btn-secondary">返回讨论区</a>
        </div>
    </div>
</body>
</html>
