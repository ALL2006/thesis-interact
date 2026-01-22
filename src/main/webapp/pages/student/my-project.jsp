<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>我的选题 - 毕业设计课题管理系统</title>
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
        .info-section { background: #f9f9f9; padding: 20px; border-radius: 8px; }
        .info-row { display: flex; padding: 10px 0; }
        .info-label { width: 120px; color: #666; font-weight: 500; }
        .info-value { flex: 1; color: #333; }
        .empty-state { text-align: center; padding: 50px 20px; color: #999; }
        .badge { display: inline-block; padding: 4px 12px; border-radius: 20px; font-size: 12px; font-weight: 500; }
        .badge-pending { background: #fff3cd; color: #856404; }
        .badge-approved { background: #d4edda; color: #155724; }
        .badge-rejected { background: #f8d7da; color: #721c24; }
        .btn { padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 14px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-success { background: #28a745; color: white; }
        .btn-danger { background: #dc3545; color: white; }
        .btn-secondary { background: #6c757d; color: white; }
    </style>
</head>
<body>
    <div class="header">
        <h1>我的选题</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <a href="${pageContext.request.contextPath}/pages/student/index.jsp">学生首页</a>
            <a href="${pageContext.request.contextPath}/project/list?status=published">浏览课题</a>
            <a href="${pageContext.request.contextPath}/selection/my" class="active">我的选题</a>
            <a href="${pageContext.request.contextPath}/group/list">小组管理</a>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>我的选题</h2>
                <a href="${pageContext.request.contextPath}/project/list?status=published" class="btn btn-primary">浏览更多课题</a>
            </div>

            <c:choose>
                <c:when test="${empty selection}">
                    <div class="card">
                        <div class="empty-state">
                            <h3>您还没有选择课题</h3>
                            <p>点击下方按钮浏览可选课题</p>
                            <br>
                            <a href="${pageContext.request.contextPath}/project/list?status=published" class="btn btn-primary">浏览课题</a>
                        </div>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="card">
                        <div class="info-section">
                            <h3 style="margin-bottom: 20px; color: #333;">选题信息</h3>
                            <div class="info-row">
                                <div class="info-label">选题ID：</div>
                                <div class="info-value">${selection.selectionId}</div>
                            </div>
                            <div class="info-row">
                                <div class="info-label">课题ID：</div>
                                <div class="info-value">${selection.projectId}</div>
                            </div>
                            <c:if test="${not empty selection.projectName}">
                                <div class="info-row">
                                    <div class="info-label">课题名称：</div>
                                    <div class="info-value"><strong>${selection.projectName}</strong></div>
                                </div>
                            </c:if>
                            <c:if test="${not empty selection.teacherName}">
                                <div class="info-row">
                                    <div class="info-label">指导教师：</div>
                                    <div class="info-value">${selection.teacherName}</div>
                                </div>
                            </c:if>
                            <div class="info-row">
                                <div class="info-label">状态：</div>
                                <div class="info-value">
                                    <span class="badge badge-${selection.status}">
                                        ${selection.status == 'pending' ? '待审核' : selection.status == 'approved' ? '已批准' : selection.status == 'rejected' ? '已拒绝' : '已取消'}
                                    </span>
                                </div>
                            </div>
                            <c:if test="${not empty selection.selectTime}">
                                <div class="info-row">
                                    <div class="info-label">选择时间：</div>
                                    <div class="info-value">${selection.selectTime}</div>
                                </div>
                            </c:if>
                        </div>

                        <div style="margin-top: 30px;">
                            <c:if test="${selection.status == 'pending'}">
                                <form method="POST" action="${pageContext.request.contextPath}/selection/cancel?id=${selection.selectionId}" style="display: inline;" onsubmit="return confirm('确定要取消选题吗？');">
                                    <button type="submit" class="btn btn-danger">取消选题</button>
                                </form>
                            </c:if>
                            <a href="${pageContext.request.contextPath}/project/detail?id=${selection.projectId}" class="btn btn-secondary">查看课题详情</a>
                        </div>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>
