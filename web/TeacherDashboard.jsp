<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Teacher" %>
<%
    Teacher teacher = (Teacher) request.getAttribute("teacher");
    if (teacher == null) {
        response.sendRedirect("LoginView.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Trang quản lý giảng viên</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Liên kết đến file CSS -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard" class="active">Trang chủ</a></li>
            <li><a href="notifications?action=view">Xem thông báo</a></li>

            <li><a href="TeacherController?action=selectCourseForGrades">Quản lý điểm</a></li>
            <li><a href="RegisterCourseForTeacher.jsp">Đăng ký môn dạy</a></li>
            <li><a href="ChangePassword3.jsp">Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <h2>Trang chủ</h2>
        <div class="info-container">
            <div class="info-item">
                <label>Mã giảng viên:</label>
                <span><%= teacher.getTeacherCode() %></span>
            </div>
            <div class="info-item">
                <label>Họ và tên:</label>
                <span><%= teacher.getFullName() %></span>
            </div>
            <div class="info-item">
                <label>Địa chỉ:</label>
                <span><%= teacher.getAddress() %></span>
            </div>
            <div class="info-item">
                <label>Khoa:</label>
                <span><%= teacher.getDepartment() %></span>
            </div>
            <div class="info-item">
                <label>Chuyên ngành:</label>
                <span><%= teacher.getSpecialization() %></span>
            </div>
            <div class="info-item">
                <label>Email:</label>
                <span><%= teacher.getEmail() %></span>
            </div>
            <div class="info-item">
                <label>Số điện thoại:</label>
                <span><%= teacher.getPhone() %></span>
            </div>
        </div>
    </div>
</div>
</body>
</html>
