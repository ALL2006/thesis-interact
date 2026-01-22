<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>小组列表 - 毕业设计课题管理系统</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f5f5f5; }
        .header { background: linear-gradient(135deg, #667eea, #764ba2); color: white; padding: 20px 30px; display: flex; justify-content: space-between; }
        .user-info a { color: white; text-decoration: none; padding: 8px 20px; background: rgba(255,255,255,0.2); border-radius: 5px; }
        .container { max-width: 1200px; margin: 30px auto; padding: 0 20px; }
        .action-bar { background: white; padding: 20px; border-radius: 10px; margin-bottom: 20px; display: flex; justify-content: space-between; }
        .group-list { background: white; border-radius: 10px; }
        .group-item { padding: 20px; border-bottom: 1px solid #eee; display: flex; justify-content: space-between; align-items: center; }
        .group-item:hover { background: #f8f9fa; }
        .btn { padding: 10px 20px; background: #667eea; color: white; text-decoration: none; border-radius: 5px; border: none; cursor: pointer; }
        .btn:hover { background: #5568d3; }
        .btn-secondary { background: #6c757d; }
        .empty-state { text-align: center; padding: 60px 20px; color: #999; }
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
        <div class="action-bar">
            <h2>可加入的小组</h2>
            <a href="${pageContext.request.contextPath}/group/create" class="btn">创建小组</a>
        </div>

        <c:if test="${empty groups}">
            <div class="group-list">
                <div class="empty-state">
                    <h3>暂无可加入的小组</h3>
                    <p>您可以创建一个新小组</p>
                </div>
            </div>
        </c:if>

        <c:if test="${not empty groups}">
            <div class="group-list">
                <c:forEach var="group" items="${groups}">
                    <div class="group-item">
                        <div>
                            <h3>${group.groupName}</h3>
                            <p>组长：${group.leaderName} | 成员：${group.currentMembers}/${group.maxMembers}</p>
                        </div>
                        <c:if test="${!group.isFull()}">
                            <a href="${pageContext.request.contextPath}/group/join?groupId=${group.groupId}" class="btn">加入</a>
                        </c:if>
                    </div>
                </c:forEach>
            </div>
        </c:if>

        <div style="margin-top: 20px;">
            <a href="${pageContext.request.contextPath}/pages/student/index.jsp" class="btn btn-secondary">返回首页</a>
        </div>
    </div>
</body>
</html>
