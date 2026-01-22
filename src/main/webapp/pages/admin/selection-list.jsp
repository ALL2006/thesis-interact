<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>选题管理 - 毕业设计课题管理系统</title>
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
        .page-header h2 { color: #333; font-size: 24px; margin-bottom: 20px; }
        .card { background: white; padding: 25px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.05); }
        .table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        .table th, .table td { padding: 12px; text-align: left; border-bottom: 1px solid #eee; }
        .table th { background: #f9f9f9; color: #666; font-weight: 500; }
        .table tr:hover { background: #f9f9f9; }
        .badge { display: inline-block; padding: 4px 12px; border-radius: 20px; font-size: 12px; font-weight: 500; }
        .badge-pending { background: #fff3cd; color: #856404; }
        .badge-approved { background: #d4edda; color: #155724; }
        .badge-rejected { background: #f8d7da; color: #721c24; }
        .badge-cancelled { background: #e2e3e5; color: #383d41; }
        .btn { padding: 8px 16px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 13px; display: inline-block; }
        .btn-sm { padding: 5px 10px; font-size: 12px; }
        .btn-success { background: #28a745; color: white; }
        .btn-danger { background: #dc3545; color: white; }
        .btn-primary { background: #667eea; color: white; }
    </style>
</head>
<body>
    <div class="header">
        <h1>选题管理</h1>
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
            <a href="${pageContext.request.contextPath}/selection/list" class="active">选题管理</a>
            <a href="${pageContext.request.contextPath}/defense/list">答辩管理</a>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>选题列表</h2>
            </div>

            <div class="card">
                <table class="table">
                    <thead>
                        <tr>
                            <th>课题ID</th>
                            <th>课题标题</th>
                            <th>学生ID</th>
                            <th>申请时间</th>
                            <th>状态</th>
                            <th>操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:choose>
                            <c:when test="${empty selections}">
                                <tr>
                                    <td colspan="6" style="text-align: center; padding: 40px; color: #999;">
                                        暂无选题数据
                                    </td>
                                </tr>
                            </c:when>
                            <c:otherwise>
                                <c:forEach var="selection" items="${selections}">
                                    <tr>
                                        <td>${selection.projectId}</td>
                                        <td>${empty selection.projectName ? '课题 #' : selection.projectName}</td>
                                        <td>${empty selection.studentName ? selection.studentId : selection.studentName}</td>
                                        <td>${selection.selectTime}</td>
                                        <td>
                                            <span class="badge badge-${selection.status}">
                                                ${selection.status == 'pending' ? '待审核' : selection.status == 'approved' ? '已批准' : selection.status == 'rejected' ? '已拒绝' : '已取消'}
                                            </span>
                                        </td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/selection/detail?id=${selection.selectionId}" class="btn btn-sm btn-primary">查看</a>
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
