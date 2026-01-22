<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>小组详情 - 毕业设计课题管理系统</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f5f5f5; }
        .header { background: linear-gradient(135deg, #667eea, #764ba2); color: white; padding: 20px 30px; display: flex; justify-content: space-between; }
        .user-info a { color: white; text-decoration: none; padding: 8px 20px; background: rgba(255,255,255,0.2); border-radius: 5px; }
        .container { max-width: 900px; margin: 30px auto; padding: 0 20px; }
        .card { background: white; border-radius: 10px; padding: 25px; margin-bottom: 20px; }
        .member-list { margin-top: 15px; }
        .member-item { padding: 10px; border-bottom: 1px solid #eee; }
        .btn { padding: 10px 20px; background: #667eea; color: white; text-decoration: none; border-radius: 5px; border: none; cursor: pointer; }
        .btn-secondary { background: #6c757d; }
        .btn-danger { background: #dc3545; }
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
        <div class="card">
            <h2>${group.groupName}</h2>
            <p>组长：${group.leaderName}</p>
            <p>成员数：${group.currentMembers}/${group.maxMembers}</p>
            <c:if test="${not empty group.description}">
                <p>描述：${group.description}</p>
            </c:if>
            <div style="margin-top: 15px;">
                <c:if test="${userId == group.leaderId}">
                    <a href="${pageContext.request.contextPath}/group/edit?groupId=${group.groupId}" class="btn">编辑小组</a>
                    <a href="${pageContext.request.contextPath}/group/dissolve?groupId=${group.groupId}" class="btn btn-danger" onclick="return confirm('确定解散小组吗？');">解散小组</a>
                </c:if>
                <c:if test="${userId != group.leaderId}">
                    <a href="${pageContext.request.contextPath}/group/leave?groupId=${group.groupId}" class="btn btn-danger" onclick="return confirm('确定退出小组吗？');">退出小组</a>
                </c:if>
            </div>
        </div>

        <div class="card">
            <h3>小组成员</h3>
            <div class="member-list">
                <c:forEach var="member" items="${members}">
                    <div class="member-item">
                        ${member.studentName} - ${member.role == 'leader' ? '组长' : '成员'}
                    </div>
                </c:forEach>
            </div>
        </div>

        <a href="${pageContext.request.contextPath}/group/my" class="btn btn-secondary">返回我的小组</a>
    </div>
</body>
</html>
