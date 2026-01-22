<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>答辩管理 - 毕业设计课题管理系统</title>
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
        .badge-scheduled { background: #d1ecf1; color: #0c5460; }
        .badge-completed { background: #d4edda; color: #155724; }
        .badge-absent { background: #f8d7da; color: #721c24; }
        .btn { padding: 8px 16px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 13px; display: inline-block; }
        .btn-sm { padding: 5px 10px; font-size: 12px; }
        .btn-primary { background: #667eea; color: white; }
        .btn-success { background: #28a745; color: white; }
        .btn-danger { background: #dc3545; color: white; }
    </style>
</head>
<body>
    <div class="header">
        <h1>答辩管理</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <a href="${pageContext.request.contextPath}/pages/admin/index.jsp">系统首页</a>
            <a href="${pageContext.request.contextPath}/user/list">用户管理</a>
            <a href="${pageContext.request.contextPath}/project/list">课题管理</a>
            <a href="${pageContext.request.contextPath}/selection/list">选题管理</a>
            <a href="${pageContext.request.contextPath}/defense/list" class="active">答辩管理</a>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>答辩列表</h2>
                <a href="${pageContext.request.contextPath}/defense/schedule" class="btn btn-success">+ 安排答辩</a>
            </div>

            <div class="card">
                <table class="table">
                    <thead>
                        <tr>
                            <th>课题ID</th>
                            <th>学生ID</th>
                            <th>答辩日期</th>
                            <th>答辩时间</th>
                            <th>答辩教室</th>
                            <th>成绩</th>
                            <th>状态</th>
                            <th>操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${empty defenseList}">
                                <tr>
                                    <td colspan="8" style="text-align: center; padding: 40px; color: #999;">
                                        暂无答辩数据
                                    </td>
                                </tr>
                            </c:when>
                            <c:otherwise>
                                <c:forEach var="defense" items="${defenseList}">
                                    <tr>
                                        <td>${defense.projectId}</td>
                                        <td>${empty defense.studentName ? defense.studentId : defense.studentName}</td>
                                        <td>${defense.defenseDate}</td>
                                        <td>${defense.defenseTime}</td>
                                        <td>${defense.defenseRoom}</td>
                                        <td>${defense.score}</td>
                                        <td>
                                            <span class="badge badge-${defense.status}">
                                                ${defense.status == 'scheduled' ? '已安排' : defense.status == 'completed' ? '已完成' : '缺席'}
                                            </span>
                                        </td>
                                        <td>
                                            <c:if test="${defense.status == 'scheduled'}">
                                                <a href="${pageContext.request.contextPath}/defense/score?id=${defense.defenseId}" class="btn btn-sm btn-success">录入成绩</a>
                                            </c:if>
                                            <a href="${pageContext.request.contextPath}/defense/detail?id=${defense.defenseId}" class="btn btn-sm btn-primary">查看</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </c:otherwise>
                        </c:choose>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>
