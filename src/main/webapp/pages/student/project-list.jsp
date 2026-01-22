<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>浏览课题 - 毕业设计课题管理系统</title>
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
        .badge-published { background: #d4edda; color: #155724; }
        .badge-closed { background: #f8d7da; color: #721c24; }
        .badge-full { background: #e2e3e5; color: #383d41; }
        .badge-easy { background: #d4edda; color: #155724; }
        .badge-medium { background: #fff3cd; color: #856404; }
        .badge-hard { background: #f8d7da; color: #721c24; }
        .btn { padding: 8px 16px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 13px; display: inline-block; }
        .btn-sm { padding: 5px 10px; font-size: 12px; }
        .btn-primary { background: #667eea; color: white; }
        .btn-success { background: #28a745; color: white; }
        .btn-secondary { background: #6c757d; color: white; }
    </style>
</head>
<body>
    <div class="header">
        <h1>浏览课题</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <a href="${pageContext.request.contextPath}/pages/student/index.jsp">学生首页</a>
            <a href="${pageContext.request.contextPath}/project/list?status=published" class="active">浏览课题</a>
            <a href="${pageContext.request.contextPath}/selection/my">我的选题</a>
            <a href="${pageContext.request.contextPath}/group/list">小组管理</a>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>可选题列表</h2>
                <a href="${pageContext.request.contextPath}/selection/my" class="btn btn-primary">我的选题</a>
            </div>

            <div class="card">
                <table class="table">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>课题标题</th>
                            <th>指导教师</th>
                            <th>分类</th>
                            <th>难度</th>
                            <th>容量</th>
                            <th>状态</th>
                            <th>操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="project" items="${projects}">
                            <tr>
                                <td>${project.projectId}</td>
                                <td>${project.title}</td>
                                <td>教师ID: ${project.teacherId}</td>
                                <td>${project.category}</td>
                                <td>
                                    <span class="badge badge-${project.difficulty}">
                                        ${project.difficulty == 'easy' ? '简单' : project.difficulty == 'medium' ? '中等' : '困难'}
                                    </span>
                                </td>
                                <td>${project.currentStudents}/${project.maxStudents}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${project.currentStudents >= project.maxStudents}">
                                            <span class="badge badge-full">已满</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge badge-published">可选</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/project/detail?id=${project.projectId}" class="btn btn-sm btn-primary">查看详情</a>
                                    <c:if test="${project.currentStudents < project.maxStudents}">
                                        <a href="${pageContext.request.contextPath}/selection/select?projectId=${project.projectId}" class="btn btn-sm btn-success" onclick="return confirm('确定要选择这个课题吗？');">选择</a>
                                    </c:if>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</body>
</html>
