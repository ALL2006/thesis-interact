<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>我的预约 - 毕业设计课题管理系统</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f5f5f5; }
        .header { background: linear-gradient(135deg, #667eea, #764ba2); color: white; padding: 20px 30px; display: flex; justify-content: space-between; }
        .user-info a { color: white; text-decoration: none; padding: 8px 20px; background: rgba(255,255,255,0.2); border-radius: 5px; }
        .container { max-width: 1000px; margin: 30px auto; padding: 0 20px; }
        .action-bar { background: white; padding: 20px; border-radius: 10px; margin-bottom: 20px; display: flex; justify-content: space-between; }
        .apt-list { background: white; border-radius: 10px; }
        .apt-item { padding: 20px; border-bottom: 1px solid #eee; display: flex; justify-content: space-between; }
        .apt-item:hover { background: #f8f9fa; }
        .badge { padding: 4px 10px; border-radius: 15px; font-size: 12px; }
        .badge-pending { background: #fff3cd; color: #856404; }
        .badge-confirmed { background: #d4edda; color: #155724; }
        .badge-cancelled { background: #f8d7da; color: #721c24; }
        .badge-completed { background: #d1ecf1; color: #0c5460; }
        .btn { padding: 10px 20px; background: #667eea; color: white; text-decoration: none; border-radius: 5px; border: none; cursor: pointer; }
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
            <h2>我的预约</h2>
            <a href="${pageContext.request.contextPath}/appointment/book" class="btn">新增预约</a>
        </div>

        <c:if test="${empty appointments}">
            <div class="apt-list">
                <div class="empty-state">
                    <h3>暂无预约记录</h3>
                    <p>点击"新增预约"开始预约教师指导</p>
                </div>
            </div>
        </c:if>

        <c:if test="${not empty appointments}">
            <div class="apt-list">
                <c:forEach var="apt" items="${appointments}">
                    <div class="apt-item">
                        <div>
                            <h3>${apt.teacherName}</h3>
                            <p>时间：<fmt:formatDate value="${apt.aptDate}" pattern="yyyy-MM-dd"/> ${apt.aptTime}</p>
                            <p>时长：${apt.duration}分钟</p>
                            <c:if test="${not empty apt.notes}">
                                <p>备注：${apt.notes}</p>
                            </c:if>
                        </div>
                        <div>
                            <span class="badge badge-${apt.status}">${apt.statusText}</span>
                            <c:if test="${apt.status == 'pending'}">
                                <form action="${pageContext.request.contextPath}/appointment/cancel" method="post" style="display:inline; margin-left:10px;">
                                    <input type="hidden" name="aptId" value="${apt.aptId}">
                                    <button type="submit" class="btn" style="padding:5px 10px; font-size:12px; background:#dc3545;">取消</button>
                                </form>
                            </c:if>
                        </div>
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
