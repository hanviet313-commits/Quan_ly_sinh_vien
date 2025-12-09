<%@ page import="model.Notification" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Quản lý thông báo</title>
    <link rel="stylesheet" href="styleadmin.css">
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

    <!-- Main Content -->
    <div class="main-content">
        <h2>Quản lý thông báo</h2>

        <!-- Form thêm thông báo -->
        <form action="notifications" method="post" class="form-container">
            <div class="form-group">
                <label>Tiêu đề:</label>
                <input type="text" name="title" required>
            </div>
            <div class="form-group">
                <label>Nội dung:</label>
                <textarea name="content" required></textarea>
            </div>
            <div class="form-group">
                <label>Nhóm đối tượng:</label>
                <select name="target_group" required>
                    <option value="ALL">Tất cả</option>
                    <option value="STUDENT">Sinh viên</option>
                    <option value="TEACHER">Giáo viên</option>
                </select>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn edit">Thêm thông báo</button>
            </div>
        </form>

        <hr>

        <!-- Danh sách thông báo -->
        <h2>Danh sách thông báo</h2>
        <table class="styled-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Tiêu đề</th>
                    <th>Nội dung</th>
                    <th>Nhóm nhận</th>
                    <th>Ngày tạo</th>
                    <th>Hành động</th>
                </tr>
            </thead>
            <tbody>
                <% 
                    List<Notification> notifications = (List<Notification>) request.getAttribute("notifications");
                    if (notifications != null && !notifications.isEmpty()) {
                        for (Notification notification : notifications) {
                %>
                    <tr>
                        <td><%= notification.getId() %></td>
                        <td><%= notification.getTitle() %></td>
                        <td><%= notification.getContent() %></td>
                        <td><%= notification.getTargetGroup() %></td>
                        <td><%= notification.getCreatedAt() %></td>
                        <td>
                            <a href="notifications?action=edit&id=<%= notification.getId() %>" class="btn edit">Sửa</a>
                            <a href="notifications?action=delete&id=<%= notification.getId() %>" onclick="return confirm('Bạn có chắc chắn muốn xóa?');" class="btn delete">Xóa</a>
                        </td>
                    </tr>
                <% 
                        }
                    } else { 
                %>
                    <tr>
                        <td colspan="6">Không có thông báo nào để hiển thị.</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
