<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>创建小组 - 毕业设计课题管理系统</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f5f5f5; }
        .header { background: linear-gradient(135deg, #667eea, #764ba2); color: white; padding: 20px 30px; display: flex; justify-content: space-between; }
        .user-info a { color: white; text-decoration: none; padding: 8px 20px; background: rgba(255,255,255,0.2); border-radius: 5px; }
        .container { max-width: 700px; margin: 30px auto; padding: 0 20px; }
        .card { background: white; border-radius: 10px; padding: 30px; }
        .form-group { margin-bottom: 20px; }
        .form-group label { display: block; margin-bottom: 5px; }
        .form-control { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 5px; }
        .btn { padding: 10px 20px; background: #667eea; color: white; border: none; border-radius: 5px; cursor: pointer; }
        .btn-secondary { background: #6c757d; }
    </style>
</head>
<body>
    <div class="header">
        <h1>毕业设计课题管理系统</h1>
        <div class="user-info">
            <span>欢迎，${realName}</span>
            <a href="${pageContext.request.contextPath}/auth/logout">退出</a>
        </div>
    </div>

    <div class="container">
        <div class="card">
            <h2 style="margin-bottom: 20px;">创建小组</h2>
            <form action="${pageContext.request.contextPath}/group/create" method="post">
                <div class="form-group">
                    <label>小组名称</label>
                    <input type="text" name="groupName" class="form-control" required>
                </div>
                <div class="form-group">
                    <label>最大成员数</label>
                    <input type="number" name="maxMembers" class="form-control" min="1" max="10" value="3" required>
                </div>
                <div class="form-group">
                    <label>描述</label>
                    <textarea name="description" class="form-control" rows="3"></textarea>
                </div>
                <button type="submit" class="btn">创建</button>
                <a href="${pageContext.request.contextPath}/group/my" class="btn btn-secondary">取消</a>
            </form>
        </div>
    </div>
</body>
</html>
