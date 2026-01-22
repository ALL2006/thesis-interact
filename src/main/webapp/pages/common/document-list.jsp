<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>文档列表 - 毕业设计课题管理系统</title>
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
        .card { background: white; padding: 25px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.05); }
        .table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        .table th, .table td { padding: 12px; text-align: left; border-bottom: 1px solid #eee; }
        .table th { background: #f9f9f9; color: #666; font-weight: 500; }
        .table tr:hover { background: #f9f9f9; }
        .btn { padding: 8px 16px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 13px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-success { background: #28a745; color: white; }
        .btn-danger { background: #dc3545; color: white; }
        .empty-state { text-align: center; padding: 50px 20px; color: #999; }
    </style>
</head>
<body>
    <div class="header">
        <h1>文档管理</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <c:if test="${role == 'student'}">
                <a href="${pageContext.request.contextPath}/pages/student/index.jsp">学生首页</a>
                <a href="${pageContext.request.contextPath}/document/list" class="active">文档管理</a>
                <a href="${pageContext.request.contextPath}/progress/list">进度管理</a>
            </c:if>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>文档列表</h2>
                <a href="${pageContext.request.contextPath}/document/upload" class="btn btn-success">+ 上传文档</a>
            </div>

            <div class="card">
                <c:choose>
                    <c:when test="${empty documents}">
                        <div class="empty-state">
                            <h3>暂无文档</h3>
                            <p>点击上方按钮上传新文档</p>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <table class="table">
                            <thead>
                                <tr>
                                    <th>文档ID</th>
                                    <th>文档名称</th>
                                    <th>文档类型</th>
                                    <th>上传时间</th>
                                    <th>操作</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="doc" items="${documents}">
                                    <tr>
                                        <td>${doc.documentId}</td>
                                        <td>${doc.documentName}</td>
                                        <td>${doc.documentType}</td>
                                        <td>${doc.uploadTime}</td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/document/download?id=${doc.documentId}" class="btn btn-primary">下载</a>
                                            <a href="${pageContext.request.contextPath}/document/delete?id=${doc.documentId}" class="btn btn-danger" onclick="return confirm('确定要删除该文档吗？');">删除</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</body>
</html>
