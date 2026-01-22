<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>访问被拒绝 - 毕业设计课题管理系统</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: #f5f5f5; min-height: 100vh; display: flex; align-items: center; justify-content: center; }
        .error-container { text-align: center; padding: 40px; }
        .error-code { font-size: 120px; font-weight: bold; color: #667eea; line-height: 1; }
        .error-title { font-size: 28px; color: #333; margin: 20px 0 10px; }
        .error-message { font-size: 16px; color: #666; margin-bottom: 30px; }
        .btn { padding: 12px 30px; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; font-size: 16px; display: inline-block; }
        .btn-primary { background: #667eea; color: white; }
        .btn-primary:hover { background: #5568d3; }
        .links { margin-top: 30px; }
        .links a { color: #667eea; text-decoration: none; margin: 0 10px; }
        .links a:hover { text-decoration: underline; }
    </style>
</head>
<body>
    <div class="error-container">
        <div class="error-code">403</div>
        <h1 class="error-title">访问被拒绝</h1>
        <p class="error-message">抱歉，您没有权限访问该页面。</p>
        <a href="${pageContext.request.contextPath}/pages/login.jsp" class="btn btn-primary">返回登录</a>
        <div class="links">
            <a href="${pageContext.request.contextPath}/">返回首页</a>
        </div>
    </div>
</body>
</html>
