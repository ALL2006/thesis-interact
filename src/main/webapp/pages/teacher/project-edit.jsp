<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>编辑课题 - 毕业设计课题管理系统</title>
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
        .form-group textarea { min-height: 150px; resize: vertical; }
        .form-group input:focus, .form-group select:focus, .form-group textarea:focus {
            outline: none; border-color: #667eea;
        }
        .form-group input[readonly] { background: #f5f5f5; }
        .form-row { display: flex; gap: 20px; }
        .form-row .form-group { flex: 1; }
        .btn { padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 14px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-secondary { background: #6c757d; color: white; }
        .alert { padding: 12px 20px; border-radius: 5px; margin-bottom: 20px; }
        .alert-danger { background: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        .required::after { content: " *"; color: #dc3545; }
    </style>
</head>
<body>
    <div class="header">
        <h1>编辑课题</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="sidebar">
            <a href="${pageContext.request.contextPath}/pages/teacher/index.jsp">教师首页</a>
            <a href="${pageContext.request.contextPath}/project/list?teacherId=${userId}">我的课题</a>
            <a href="${pageContext.request.contextPath}/selection/pending">待审核选题</a>
            <a href="${pageContext.request.contextPath}/appointment/list">学生预约</a>
        </div>

        <div class="main-content">
            <div class="page-header">
                <h2>编辑课题</h2>
                <a href="${pageContext.request.contextPath}/project/list?teacherId=${userId}" class="btn btn-secondary">返回列表</a>
            </div>

            <div class="card">
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>

                <form method="POST" action="${pageContext.request.contextPath}/project/edit">
                    <input type="hidden" name="projectId" value="${project.projectId}">

                    <div class="form-group">
                        <label>课题ID</label>
                        <input type="text" value="${project.projectId}" readonly>
                    </div>

                    <div class="form-group">
                        <label for="title" class="required">课题标题</label>
                        <input type="text" id="title" name="title" required value="${project.title}" placeholder="请输入课题标题">
                    </div>

                    <div class="form-group">
                        <label for="description" class="required">课题描述</label>
                        <textarea id="description" name="description" required placeholder="请详细描述课题内容、研究目标、技术要求等">${project.description}</textarea>
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label for="category" class="required">课题分类</label>
                            <select id="category" name="category" required>
                                <option value="">请选择分类</option>
                                <option value="软件工程" ${project.category == '软件工程' ? 'selected' : ''}>软件工程</option>
                                <option value="人工智能" ${project.category == '人工智能' ? 'selected' : ''}>人工智能</option>
                                <option value="数据科学" ${project.category == '数据科学' ? 'selected' : ''}>数据科学</option>
                                <option value="网络安全" ${project.category == '网络安全' ? 'selected' : ''}>网络安全</option>
                                <option value="物联网" ${project.category == '物联网' ? 'selected' : ''}>物联网</option>
                                <option value="嵌入式系统" ${project.category == '嵌入式系统' ? 'selected' : ''}>嵌入式系统</option>
                                <option value="其他" ${project.category == '其他' ? 'selected' : ''}>其他</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label for="difficulty" class="required">难度等级</label>
                            <select id="difficulty" name="difficulty" required>
                                <option value="">请选择难度</option>
                                <option value="easy" ${project.difficulty == 'easy' ? 'selected' : ''}>简单</option>
                                <option value="medium" ${project.difficulty == 'medium' ? 'selected' : ''}>中等</option>
                                <option value="hard" ${project.difficulty == 'hard' ? 'selected' : ''}>困难</option>
                            </select>
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="maxStudents" class="required">最大学生数</label>
                        <input type="number" id="maxStudents" name="maxStudents" min="1" max="10" required value="${project.maxStudents}" placeholder="请输入可接收的学生数量">
                    </div>

                    <div style="margin-top: 30px;">
                        <button type="submit" class="btn btn-primary">保存修改</button>
                        <a href="${pageContext.request.contextPath}/project/list?teacherId=${userId}" class="btn btn-secondary">取消</a>
                    </div>
                </form>
            </div>
        </div>
    </div>
</body>
</html>
