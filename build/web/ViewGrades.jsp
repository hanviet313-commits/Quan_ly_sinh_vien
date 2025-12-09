<%@ page import="java.util.*, model.Grades" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Xem điểm</title>
    <link rel="stylesheet" href="styleadmin.css">
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard">Trang chủ</a></li>
            <li><a href="notifications?action=view" >Xem thông báo</a></li>
            <li><a href="RegisterCourse.jsp">Đăng ký khóa học</a></li>
            <li><a href="ViewGrades" class="active">Xem điểm</a></li>
            <li><a href="ChangePassword2.jsp">Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Nội dung chính -->
    <div class="main-content">
        <h2>Điểm của bạn</h2>
        <%
            List<Grades> studentGradesList = (List<Grades>) request.getAttribute("studentGradesList");
            if (studentGradesList == null || studentGradesList.isEmpty()) {
        %>
        <p>Bạn chưa có điểm nào.</p>
        <% } else { %>
        <div class="table-container">
            <table class="styled-table">
                <thead>
                    <tr>
                        <th>Tên môn học</th>
                        <th>Điểm</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Grades grade : studentGradesList) { %>
                    <tr>
                        <td><%= grade.getCourseName() %></td>
                        <td><%= grade.getGrade() %></td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
        <% } %>
    </div>
</div>
</body>
</html>
