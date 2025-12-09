<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="model.Notification" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách thông báo</title>
    <link rel="stylesheet" href="styleadmin.css">
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard" >Trang chủ</a></li>
            <li><a href="notifications?action=view" class="active">Xem thông báo</a></li>
            <li><a href="TeacherController?action=selectCourseForGrades">Quản lý điểm</a></li>
            <li><a href="RegisterCourseForTeacher.jsp">Đăng ký môn dạy</a></li>
            <li><a href="ChangePassword3.jsp" >Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <h2>Danh sách thông báo</h2>
        <table class="styled-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Tiêu đề</th>
                    <th>Nội dung</th>
                    <th>Nhóm nhận</th>
                    <th>Ngày tạo</th>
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
                </tr>
                <% 
                        }
                    } else { 
                %>
                <tr>
                    <td colspan="5">Không có thông báo nào để hiển thị.</td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
