<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.User" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đổi mật khẩu</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Đảm bảo liên kết đúng file CSS -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard" >Trang chủ</a></li>
            <li><a href="notifications?action=view">Xem thông báo</a></li>
            <li><a href="TeacherController?action=selectCourseForGrades">Quản lý điểm</a></li>
            <li><a href="RegisterCourseForTeacher.jsp">Đăng ký môn dạy</a></li>
            <li><a href="ChangePassword3.jsp" class="active">Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <h2>Đổi mật khẩu</h2>
        <div class="form-container">
            <form action="ChangePasswordServlet" method="post">
                <div class="form-group">
                    <label for="currentPassword">Mật khẩu hiện tại:</label>
                    <input type="password" id="currentPassword" name="currentPassword" required>
                </div>
                <div class="form-group">
                    <label for="newPassword">Mật khẩu mới:</label>
                    <input type="password" id="newPassword" name="newPassword" required>
                </div>
                <div class="form-group">
                    <label for="confirmPassword">Xác nhận mật khẩu mới:</label>
                    <input type="password" id="confirmPassword" name="confirmPassword" required>
                </div>
                <div class="form-actions">
                    <button type="submit" class="btn edit">Đổi mật khẩu</button>
                    <a href="Dashboard" class="btn delete">Hủy</a>
                </div>
            </form>
        </div>

        <!-- Thông báo lỗi hoặc thành công -->
        <% String errorMessage = (String) request.getAttribute("errorMessage"); %>
        <% if (errorMessage != null) { %>
            <p class="error-message"><%= errorMessage %></p>
        <% } %>

        <% String successMessage = (String) request.getAttribute("successMessage"); %>
        <% if (successMessage != null) { %>
            <p class="success-message"><%= successMessage %></p>
        <% } %>
    </div>
</div>
</body>
</html>
