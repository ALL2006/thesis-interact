<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>课题详情 - 毕业设计课题管理系统</title>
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
        .detail-row { display: flex; padding: 15px 0; border-bottom: 1px solid #eee; }
        .detail-label { width: 150px; font-weight: 500; color: #666; }
        .detail-value { flex: 1; color: #333; line-height: 1.6; }
        .description { background: #f9f9f9; padding: 20px; border-radius: 8px; margin-top: 10px; line-height: 1.8; }
        .badge { display: inline-block; padding: 4px 12px; border-radius: 20px; font-size: 12px; font-weight: 500; }
        .badge-draft { background: #e2e3e5; color: #383d41; }
        .badge-published { background: #d4edda; color: #155724; }
        .badge-closed { background: #f8d7da; color: #721c24; }
        .badge-completed { background: #cce5ff; color: #004085; }
        .badge-easy { background: #d4edda; color: #155724; }
        .badge-medium { background: #fff3cd; color: #856404; }
        .badge-hard { background: #f8d7da; color: #721c24; }
        .btn { padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 14px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-success { background: #28a745; color: white; }
        .btn-warning { background: #ffc107; color: #333; }
        .btn-danger { background: #dc3545; color: white; }
        .btn-secondary { background: #6c757d; color: white; }
    </style>
</head>
<body>
    <div class="header">
        <h1>课题详情</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <c:if test="${role == 'admin'}">
                <a href="${pageContext.request.contextPath}/pages/admin/index.jsp">系统首页</a>
                <a href="${pageContext.request.contextPath}/user/list">用户管理</a>
                <a href="${pageContext.request.contextPath}/project/list">课题管理</a>
                <a href="${pageContext.request.contextPath}/selection/list">选题管理</a>
                <a href="${pageContext.request.contextPath}/defense/list">答辩管理</a>
            </c:if>
            <c:if test="${role == 'teacher'}">
                <a href="${pageContext.request.contextPath}/pages/teacher/index.jsp">教师首页</a>
                <a href="${pageContext.request.contextPath}/project/list?teacherId=${userId}">我的课题</a>
                <a href="${pageContext.request.contextPath}/selection/pending">待审核选题</a>
                <a href="${pageContext.request.contextPath}/appointment/list">学生预约</a>
            </c:if>
            <c:if test="${role == 'student'}">
                <a href="${pageContext.request.contextPath}/pages/student/index.jsp">学生首页</a>
                <a href="${pageContext.request.contextPath}/project/list?status=published">浏览课题</a>
                <a href="${pageContext.request.contextPath}/selection/my">我的选题</a>
                <a href="${pageContext.request.contextPath}/group/list">小组管理</a>
            </c:if>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>课题详情</h2>
                <a href="${pageContext.request.contextPath}/project/list" class="btn btn-secondary">返回列表</a>
            </div>

            <div class="card">
                <div class="detail-row">
                    <div class="detail-label">课题ID：</div>
                    <div class="detail-value">${project.projectId}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">课题标题：</div>
                    <div class="detail-value"><strong>${project.title}</strong></div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">指导教师：</div>
                    <div class="detail-value">
                        教师ID: ${project.teacherId}
                        <c:if test="${not empty project.teacherName}">（${project.teacherName}）</c:if>
                    </div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">课题分类：</div>
                    <div class="detail-value">${project.category}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">难度等级：</div>
                    <div class="detail-value">
                        <span class="badge badge-${project.difficulty}">
                            ${project.difficulty == 'easy' ? '简单' : project.difficulty == 'medium' ? '中等' : '困难'}
                        </span>
                    </div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">容量：</div>
                    <div class="detail-value">${project.currentStudents} / ${project.maxStudents}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">状态：</div>
                    <div class="detail-value">
                        <span class="badge badge-${project.status}">
                            ${project.status == 'draft' ? '草稿' : project.status == 'published' ? '已发布' : project.status == 'closed' ? '已关闭' : '已完成'}
                        </span>
                    </div>
                </div>
                <c:if test="${not empty project.createTime}">
                    <div class="detail-row">
                        <div class="detail-label">创建时间：</div>
                        <div class="detail-value">${project.createTime}</div>
                    </div>
                </c:if>
                <div class="detail-row" style="border-bottom: none;">
                    <div class="detail-label">课题描述：</div>
                    <div class="detail-value"></div>
                </div>
                <div class="description">
                    <p>${project.description}</p>
                </div>

                <div style="margin-top: 30px; padding-top: 20px; border-top: 1px solid #eee;">
                    <c:if test="${role == 'student' and project.isAvailable()}">
                        <a href="${pageContext.request.contextPath}/selection/select?projectId=${project.projectId}" class="btn btn-success" onclick="return confirm('确定要选择这个课题吗？');">选择此课题</a>
                    </c:if>
                    <c:if test="${role == 'teacher' and project.teacherId == userId}">
                        <a href="${pageContext.request.contextPath}/project/edit?id=${project.projectId}" class="btn btn-primary">编辑课题</a>
                        <c:if test="${project.status == 'draft'}">
                            <form method="POST" action="${pageContext.request.contextPath}/project/publish?id=${project.projectId}" style="display: inline;">
                                <button type="submit" class="btn btn-success">发布课题</button>
                            </form>
                        </c:if>
                        <c:if test="${project.status == 'published'}">
                            <form method="POST" action="${pageContext.request.contextPath}/project/close?id=${project.projectId}" style="display: inline;">
                                <button type="submit" class="btn btn-warning">关闭选题</button>
                            </form>
                        </c:if>
                    </c:if>
                    <c:if test="${role == 'admin'}">
                        <form method="POST" action="${pageContext.request.contextPath}/project/delete?id=${project.projectId}" style="display: inline;" onsubmit="return confirm('确定要删除这个课题吗？');">
                            <button type="submit" class="btn btn-danger">删除课题</button>
                        </form>
                    </c:if>
                    <a href="${pageContext.request.contextPath}/project/list" class="btn btn-secondary">返回列表</a>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
