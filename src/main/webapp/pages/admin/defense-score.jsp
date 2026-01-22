<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>录入成绩 - 毕业设计课题管理系统</title>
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
        .info-section { background: #f9f9f9; padding: 20px; border-radius: 8px; margin-bottom: 25px; }
        .info-row { display: flex; padding: 10px 0; }
        .info-label { width: 120px; color: #666; font-weight: 500; }
        .info-value { flex: 1; color: #333; }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; margin-bottom: 8px; color: #333; font-weight: 500; }
        .form-group input, .form-group textarea {
            width: 100%; padding: 12px 15px; border: 1px solid #ddd; border-radius: 5px; font-size: 14px;
        }
        .form-group input:focus, .form-group textarea:focus {
            outline: none; border-color: #667eea;
        }
        .form-group textarea { min-height: 120px; resize: vertical; }
        .score-input { font-size: 18px; font-weight: bold; text-align: center; }
        .btn { padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 14px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-secondary { background: #6c757d; color: white; }
        .alert { padding: 12px 20px; border-radius: 5px; margin-bottom: 20px; }
        .alert-danger { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        .badge { display: inline-block; padding: 4px 12px; border-radius: 20px; font-size: 12px; font-weight: 500; }
        .badge-scheduled { background: #d1ecf1; color: #0c5460; }
    </style>
</head>
<body>
    <div class="header">
        <h1>录入成绩</h1>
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
                <h2>录入答辩成绩</h2>
                <a href="${pageContext.request.contextPath}/defense/list" class="btn btn-secondary">返回列表</a>
            </div>

            <div class="card">
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>

                <div class="info-section">
                    <h3 style="margin-bottom: 15px; color: #333;">答辩信息</h3>
                    <div class="info-row">
                        <div class="info-label">答辩ID：</div>
                        <div class="info-value">${defense.defenseId}</div>
                    </div>
                    <div class="info-row">
                        <div class="info-label">课题ID：</div>
                        <div class="info-value">${defense.projectId}</div>
                    </div>
                    <c:if test="${not empty defense.projectName}">
                        <div class="info-row">
                            <div class="info-label">课题名称：</div>
                            <div class="info-value">${defense.projectName}</div>
                        </div>
                    </c:if>
                    <div class="info-row">
                        <div class="info-label">学生ID：</div>
                        <div class="info-value">${defense.studentId}</div>
                    </div>
                    <c:if test="${not empty defense.studentName}">
                        <div class="info-row">
                            <div class="info-label">学生姓名：</div>
                            <div class="info-value">${defense.studentName}</div>
                        </div>
                    </c:if>
                    <div class="info-row">
                        <div class="info-label">答辩日期：</div>
                        <div class="info-value">${defense.defenseDate}</div>
                    </div>
                    <div class="info-row">
                        <div class="info-label">答辩时间：</div>
                        <div class="info-value">${defense.defenseTime}</div>
                    </div>
                    <div class="info-row">
                        <div class="info-label">答辩教室：</div>
                        <div class="info-value">${defense.defenseRoom}</div>
                    </div>
                    <div class="info-row">
                        <div class="info-label">状态：</div>
                        <div class="info-value">
                            <span class="badge badge-${defense.status}">
                                ${defense.status == 'scheduled' ? '已安排' : '已完成'}
                            </span>
                        </div>
                    </div>
                </div>

                <form method="POST" action="${pageContext.request.contextPath}/defense/score">
                    <input type="hidden" name="defenseId" value="${defense.defenseId}">

                    <div class="form-group">
                        <label for="score">答辩成绩（0-100）*</label>
                        <input type="number" id="score" name="score" class="score-input"
                               min="0" max="100" step="0.5" required
                               value="${defense.score != null ? defense.score : ''}"
                               placeholder="请输入成绩">
                    </div>

                    <div class="form-group">
                        <label for="comment">评语</label>
                        <textarea id="comment" name="comment" placeholder="请输入评语（可选）">${defense.comment != null ? defense.comment : ''}</textarea>
                    </div>

                    <div style="margin-top: 30px;">
                        <button type="submit" class="btn btn-primary">提交成绩</button>
                        <a href="${pageContext.request.contextPath}/defense/list" class="btn btn-secondary">取消</a>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <script>
        // 简单的表单验证
        document.querySelector('form').addEventListener('submit', function(e) {
            var score = document.getElementById('score').value;
            if (score < 0 || score > 100) {
                e.preventDefault();
                alert('成绩必须在0-100之间！');
            }
        });
    </script>
</body>
</html>
