<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="model.Notification" %>
<%
    Notification notification = (Notification) request.getAttribute("notification");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chỉnh sửa thông báo</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Liên kết CSS -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard">Trang chủ</a></li>
            <li><a href="StudentController?action=list">Quản lý sinh viên</a></li>
            <li><a href="TeacherController?action=list">Quản lý giảng viên</a></li>
            <li><a href="CourseController?action=list">Quản lý khóa học</a></li>
            <li><a href="notifications?action=list" class="active">Quản lý thông báo</a></li>
            <li><a href="ChangePassword.jsp">Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Nội dung chính -->
    <div class="main-content">
        <h2>Chỉnh sửa thông báo</h2>
        <form action="notifications" method="post" class="form-container">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="<%= notification.getId() %>">
            <div class="form-group">
                <label for="title">Tiêu đề:</label>
                <input type="text" id="title" name="title" value="<%= notification.getTitle() %>" required>
            </div>
            <div class="form-group">
                <label for="content">Nội dung:</label>
                <textarea id="content" name="content" required><%= notification.getContent() %></textarea>
            </div>
            <div class="form-group">
                <label for="target_group">Nhóm đối tượng:</label>
                <select id="target_group" name="target_group">
                    <option value="ALL" <%= "ALL".equals(notification.getTargetGroup()) ? "selected" : "" %>>Tất cả</option>
                    <option value="STUDENT" <%= "STUDENT".equals(notification.getTargetGroup()) ? "selected" : "" %>>Sinh viên</option>
                    <option value="TEACHER" <%= "TEACHER".equals(notification.getTargetGroup()) ? "selected" : "" %>>Giảng viên</option>
                </select>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn edit">Cập nhật</button>
                <a href="notifications?action=list" class="btn delete">Hủy</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
