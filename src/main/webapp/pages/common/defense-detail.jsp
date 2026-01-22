<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>答辩详情 - 毕业设计课题管理系统</title>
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
        .detail-row { display: flex; padding: 15px 0; border-bottom: 1px solid #eee; }
        .detail-label { width: 150px; font-weight: 500; color: #666; }
        .detail-value { flex: 1; color: #333; }
        .badge { display: inline-block; padding: 4px 12px; border-radius: 20px; font-size: 12px; font-weight: 500; }
        .badge-scheduled { background: #d1ecf1; color: #0c5460; }
        .badge-completed { background: #d4edda; color: #155724; }
        .badge-absent { background: #f8d7da; color: #721c24; }
        .btn { padding: 8px 16px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 13px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-secondary { background: #6c757d; color: white; }
        .btn-danger { background: #dc3545; color: white; }
        .comment-box { background: #f9f9f9; padding: 15px; border-radius: 5px; margin-top: 10px; }
        .comment-box h4 { color: #666; margin-bottom: 10px; font-size: 14px; }
        .comment-box p { color: #333; line-height: 1.6; }
    </style>
</head>
<body>
    <div class="header">
        <h1>答辩详情</h1>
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
                <h2>答辩详情</h2>
                <a href="${pageContext.request.contextPath}/defense/list" class="btn btn-secondary">返回列表</a>
            </div>

            <div class="card">
                <div class="detail-row">
                    <div class="detail-label">答辩ID：</div>
                    <div class="detail-value">${defense.defenseId}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">课题ID：</div>
                    <div class="detail-value">${defense.projectId}</div>
                </div>
                <c:if test="${not empty defense.projectName}">
                    <div class="detail-row">
                        <div class="detail-label">课题名称：</div>
                        <div class="detail-value">${defense.projectName}</div>
                    </div>
                </c:if>
                <div class="detail-row">
                    <div class="detail-label">学生ID：</div>
                    <div class="detail-value">${defense.studentId}</div>
                </div>
                <c:if test="${not empty defense.studentName}">
                    <div class="detail-row">
                        <div class="detail-label">学生姓名：</div>
                        <div class="detail-value">${defense.studentName}</div>
                    </div>
                </c:if>
                <div class="detail-row">
                    <div class="detail-label">答辩日期：</div>
                    <div class="detail-value">${defense.defenseDate}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">答辩时间：</div>
                    <div class="detail-value">${defense.defenseTime}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">答辩教室：</div>
                    <div class="detail-value">${defense.defenseRoom}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">答辩状态：</div>
                    <div class="detail-value">
                        <span class="badge badge-${defense.status}">
                            ${defense.status == 'scheduled' ? '已安排' : defense.status == 'completed' ? '已完成' : '缺席'}
                        </span>
                    </div>
                </div>
                <c:if test="${defense.score != null}">
                    <div class="detail-row">
                        <div class="detail-label">答辩成绩：</div>
                        <div class="detail-value"><strong>${defense.score}</strong> 分</div>
                    </div>
                </c:if>
                <c:if test="${not empty defense.comment}">
                    <div class="detail-row" style="border-bottom: none;">
                        <div class="detail-label">评语：</div>
                        <div class="detail-value"></div>
                    </div>
                    <div class="comment-box">
                        <h4>教师评语</h4>
                        <p>${defense.comment}</p>
                    </div>
                </c:if>

                <div style="margin-top: 25px; padding-top: 20px; border-top: 1px solid #eee;">
                    <c:if test="${defense.status == 'scheduled'}">
                        <a href="${pageContext.request.contextPath}/defense/score?id=${defense.defenseId}" class="btn btn-primary">录入成绩</a>
                    </c:if>
                    <form method="POST" action="${pageContext.request.contextPath}/defense/delete?id=${defense.defenseId}" style="display: inline;" onsubmit="return confirm('确定要删除这条答辩记录吗？');">
                        <button type="submit" class="btn btn-danger">删除记录</button>
                    </form>
                    <a href="${pageContext.request.contextPath}/defense/list" class="btn btn-secondary">返回列表</a>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
