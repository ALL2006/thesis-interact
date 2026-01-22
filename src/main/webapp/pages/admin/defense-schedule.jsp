<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>安排答辩 - 毕业设计课题管理系统</title>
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
        .card { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.05); }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; margin-bottom: 8px; color: #333; font-weight: 500; }
        .form-group input, .form-group select, .form-group textarea {
            width: 100%; padding: 10px 15px; border: 1px solid #ddd; border-radius: 5px; font-size: 14px;
        }
        .form-group input:focus, .form-group select:focus, .form-group textarea:focus {
            outline: none; border-color: #667eea;
        }
        .form-row { display: flex; gap: 20px; }
        .form-row .form-group { flex: 1; }
        .btn { padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 14px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-secondary { background: #6c757d; color: white; }
        .alert { padding: 12px 20px; border-radius: 5px; margin-bottom: 20px; }
        .alert-danger { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
    </style>
</head>
<body>
    <div class="header">
        <h1>安排答辩</h1>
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
            <a href="${pageContext.request.contextPath}/defense/list">答辩管理</a>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>安排答辩</h2>
                <a href="${pageContext.request.contextPath}/defense/list" class="btn btn-secondary">返回列表</a>
            </div>

            <div class="card">
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>

                <form method="POST" action="${pageContext.request.contextPath}/defense/schedule">
                    <c:if test="${not empty selection}">
                        <input type="hidden" name="projectId" value="${selection.projectId}">
                        <input type="hidden" name="studentId" value="${selection.studentId}">
                        <div class="form-group">
                            <label>课题信息</label>
                            <input type="text" value="课题ID: ${selection.projectId}" readonly style="background: #f5f5f5;">
                        </div>
                        <div class="form-group">
                            <label>学生信息</label>
                            <input type="text" value="学生ID: ${selection.studentId}" readonly style="background: #f5f5f5;">
                        </div>
                    </c:if>

                    <c:if test="${empty selection}">
                        <div class="form-row">
                            <div class="form-group">
                                <label for="projectId">课题ID *</label>
                                <input type="number" id="projectId" name="projectId" required placeholder="请输入课题ID">
                            </div>
                            <div class="form-group">
                                <label for="studentId">学生ID *</label>
                                <input type="number" id="studentId" name="studentId" required placeholder="请输入学生ID">
                            </div>
                        </div>
                    </c:if>

                    <div class="form-row">
                        <div class="form-group">
                            <label for="defenseDate">答辩日期 *</label>
                            <input type="date" id="defenseDate" name="defenseDate" required>
                        </div>
                        <div class="form-group">
                            <label for="defenseTime">答辩时间 *</label>
                            <input type="time" id="defenseTime" name="defenseTime" required>
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="defenseRoom">答辩教室 *</label>
                        <input type="text" id="defenseRoom" name="defenseRoom" required placeholder="例如：A101">
                    </div>

                    <div style="margin-top: 30px;">
                        <button type="submit" class="btn btn-primary">确认安排</button>
                        <a href="${pageContext.request.contextPath}/defense/list" class="btn btn-secondary">取消</a>
                    </div>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
