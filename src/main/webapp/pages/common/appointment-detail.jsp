<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>预约详情 - 毕业设计课题管理系统</title>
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
        .detail-value { flex: 1; color: #333; }
        .badge { display: inline-block; padding: 4px 12px; border-radius: 20px; font-size: 12px; font-weight: 500; }
        .badge-pending { background: #fff3cd; color: #856404; }
        .badge-approved { background: #d4edda; color: #155724; }
        .badge-rejected { background: #f8d7da; color: #721c24; }
        .badge-completed { background: #cce5ff; color: #004085; }
        .btn { padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 14px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-success { background: #28a745; color: white; }
        .btn-danger { background: #dc3545; color: white; }
        .btn-secondary { background: #6c757d; color: white; }
    </style>
</head>
<body>
    <div class="header">
        <h1>预约详情</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <c:if test="${role == 'teacher'}">
                <a href="${pageContext.request.contextPath}/pages/teacher/index.jsp">教师首页</a>
                <a href="${pageContext.request.contextPath}/project/list?teacherId=${userId}">我的课题</a>
                <a href="${pageContext.request.contextPath}/appointment/list" class="active">学生预约</a>
            </c:if>
            <c:if test="${role == 'student'}">
                <a href="${pageContext.request.contextPath}/pages/student/index.jsp">学生首页</a>
                <a href="${pageContext.request.contextPath}/appointment/my">我的预约</a>
            </c:if>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>预约详情</h2>
                <c:if test="${role == 'teacher'}">
                    <a href="${pageContext.request.contextPath}/appointment/list" class="btn btn-secondary">返回列表</a>
                </c:if>
                <c:if test="${role == 'student'}">
                    <a href="${pageContext.request.contextPath}/appointment/my" class="btn btn-secondary">返回列表</a>
                </c:if>
            </div>

            <div class="card">
                <div class="detail-row">
                    <div class="detail-label">预约ID：</div>
                    <div class="detail-value">${appointment.appointmentId}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">学生ID：</div>
                    <div class="detail-value">${appointment.studentId}</div>
                </div>
                <c:if test="${not empty appointment.studentName}">
                    <div class="detail-row">
                        <div class="detail-label">学生姓名：</div>
                        <div class="detail-value">${appointment.studentName}</div>
                    </div>
                </c:if>
                <c:if test="${not empty appointment.teacherId}">
                    <div class="detail-row">
                        <div class="detail-label">教师ID：</div>
                        <div class="detail-value">${appointment.teacherId}</div>
                    </div>
                </c:if>
                <div class="detail-row">
                    <div class="detail-label">预约日期：</div>
                    <div class="detail-value">${appointment.appointmentDate}</div>
                </div>
                <div class="detail-row">
                    <div class="detail-label">预约时间：</div>
                    <div class="detail-value">${appointment.appointmentTime}</div>
                </div>
                <c:if test="${not empty appointment.reason}">
                    <div class="detail-row">
                        <div class="detail-label">预约原因：</div>
                        <div class="detail-value">${appointment.reason}</div>
                    </div>
                </c:if>
                <div class="detail-row">
                    <div class="detail-label">状态：</div>
                    <div class="detail-value">
                        <span class="badge badge-${appointment.status}">
                            ${appointment.status == 'pending' ? '待确认' : appointment.status == 'approved' ? '已接受' : appointment.status == 'rejected' ? '已拒绝' : '已完成'}
                        </span>
                    </div>
                </div>

                <div style="margin-top: 30px; padding-top: 20px; border-top: 1px solid #eee;">
                    <c:if test="${role == 'teacher' and appointment.status == 'pending'}">
                        <form method="POST" action="${pageContext.request.contextPath}/appointment/approve?id=${appointment.appointmentId}" style="display: inline;">
                            <button type="submit" class="btn btn-success">接受预约</button>
                        </form>
                        <form method="POST" action="${pageContext.request.contextPath}/appointment/reject?id=${appointment.appointmentId}" style="display: inline;" onsubmit="return confirm('确定要拒绝该预约吗？');">
                            <button type="submit" class="btn btn-danger">拒绝预约</button>
                        </form>
                    </c:if>
                    <c:if test="${role == 'student' and appointment.status == 'pending'}">
                        <form method="POST" action="${pageContext.request.contextPath}/appointment/cancel?id=${appointment.appointmentId}" style="display: inline;" onsubmit="return confirm('确定要取消预约吗？');">
                            <button type="submit" class="btn btn-danger">取消预约</button>
                        </form>
                    </c:if>
                    <c:if test="${role == 'teacher'}">
                        <a href="${pageContext.request.contextPath}/appointment/list" class="btn btn-secondary">返回列表</a>
                    </c:if>
                    <c:if test="${role == 'student'}">
                        <a href="${pageContext.request.contextPath}/appointment/my" class="btn btn-secondary">返回列表</a>
                    </c:if>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
