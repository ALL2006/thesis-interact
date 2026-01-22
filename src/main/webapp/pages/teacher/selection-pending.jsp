<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>待审核选题 - 毕业设计课题管理系统</title>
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
        .badge { display: inline-block; padding: 4px 12px; border-radius: 20px; font-size: 12px; font-weight: 500; }
        .badge-pending { background: #fff3cd; color: #856404; }
        .btn { padding: 8px 16px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 13px; display: inline-block; }
        .btn-sm { padding: 5px 10px; font-size: 12px; }
        .btn-primary { background: #667eea; color: white; }
        .btn-success { background: #28a745; color: white; }
        .btn-danger { background: #dc3545; color: white; }
        .empty-state { text-align: center; padding: 50px 20px; color: #999; }
    </style>
</head>
<body>
    <div class="header">
        <h1>待审核选题</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <a href="${pageContext.request.contextPath}/pages/teacher/index.jsp">教师首页</a>
            <a href="${pageContext.request.contextPath}/project/list?teacherId=${userId}">我的课题</a>
            <a href="${pageContext.request.contextPath}/selection/pending" class="active">待审核选题</a>
            <a href="${pageContext.request.contextPath}/appointment/list">学生预约</a>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>待审核选题列表</h2>
                <a href="${pageContext.request.contextPath}/project/list?teacherId=${userId}" class="btn btn-primary">我的课题</a>
            </div>

            <div class="card">
                <c:choose>
                    <c:when test="${empty selections}">
                        <div class="empty-state">
                            <h3>暂无待审核选题</h3>
                            <p>学生选择的课题将在此显示</p>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <table class="table">
                            <thead>
                                <tr>
                                    <th>选题ID</th>
                                    <th>课题名称</th>
                                    <th>学生姓名</th>
                                    <th>申请时间</th>
                                    <th>状态</th>
                                    <th>操作</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="selection" items="${selections}">
                                    <tr>
                                        <td>${selection.selectionId}</td>
                                        <td>
                                            <c:if test="${not empty selection.projectName}">${selection.projectName}</c:if>
                                            <c:if test="${empty selection.projectName}">课题ID: ${selection.projectId}</c:if>
                                        </td>
                                        <td>
                                            <c:if test="${not empty selection.studentName}">${selection.studentName}</c:if>
                                            <c:if test="${empty selection.studentName}">学生ID: ${selection.studentId}</c:if>
                                        </td>
                                        <td>${selection.selectTime}</td>
                                        <td>
                                            <span class="badge badge-${selection.status}">
                                                ${selection.status == 'pending' ? '待审核' : selection.status == 'approved' ? '已批准' : '已拒绝'}
                                            </span>
                                        </td>
                                        <td>
                                            <c:if test="${selection.status == 'pending'}">
                                                <a href="${pageContext.request.contextPath}/selection/detail?id=${selection.selectionId}" class="btn btn-sm btn-primary">查看</a>
                                                <form method="POST" action="${pageContext.request.contextPath}/selection/approve?id=${selection.selectionId}" style="display: inline;">
                                                    <button type="submit" class="btn btn-sm btn-success">批准</button>
                                                </form>
                                                <form method="POST" action="${pageContext.request.contextPath}/selection/reject?id=${selection.selectionId}" style="display: inline;" onsubmit="return confirm('确定要拒绝该选题吗？');">
                                                    <button type="submit" class="btn btn-sm btn-danger">拒绝</button>
                                                </form>
                                            </c:if>
                                            <c:if test="${selection.status != 'pending'}">
                                                <a href="${pageContext.request.contextPath}/selection/detail?id=${selection.selectionId}" class="btn btn-sm btn-primary">查看</a>
                                            </c:if>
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
