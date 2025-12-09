<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> 
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="stylelogin.css"> <!-- Đường dẫn đến CSS -->
</head>
<body>
    <div class="login-container">
        <h2>Đăng nhập hệ thống</h2>
        <form action="LoginServlet" method="post"> <!-- Chuyển form đến LoginServlet -->
            <label>Tài khoản:</label>
            <input type="text" name="username" required>
            
            <label>Mật khẩu:</label>
            <input type="password" name="password" required>
            
            <button type="submit">Đăng nhập</button>
        </form>

        <!-- Hiển thị thông báo lỗi nếu có -->
        <%
            String errorMessage = (String) request.getAttribute("errorMessage");
            if (errorMessage != null) {
        %>
            <p><%= errorMessage %></p>
        <%
            }
        %>
    </div>
</body>
</html>
