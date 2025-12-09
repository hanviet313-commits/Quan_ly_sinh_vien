<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Teacher" %>

<%
    Teacher teacher = (Teacher) request.getAttribute("teacher");
    if (teacher == null) {
        response.sendRedirect("TeacherController?action=list");
        return;
    }
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thông tin giảng viên</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Kết nối file CSS -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
         <ul>
            <li><a href="Dashboard">Trang chủ</a></li>
            <li><a href="StudentController?action=list">Quản lý sinh viên</a></li>
            <li><a href="TeacherController?action=list" class="active">Quản lý giảng viên</a></li>
            <li><a href="CourseController?action=list">Quản lý khóa học</a></li>
            <li><a href="notifications?action=list" >Quản lý thông báo</a></li>
            <li><a href="ChangePassword.jsp" >Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <h2>Thông tin giảng viên</h2>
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
                <label>Email:</label>
                <span><%= teacher.getEmail() %></span>
            </div>
            <div class="info-item">
                <label>Số điện thoại:</label>
                <span><%= teacher.getPhone() %></span>
            </div>
            <div class="info-item">
                <label>Địa chỉ:</label>
                <span><%= teacher.getAddress() %></span>
            </div>
            <div class="info-item">
                <label>Giới tính:</label>
                <span><%= teacher.getGender() %></span>
            </div>
            <div class="info-item">
                <label>Ngày sinh:</label>
                <span><%= teacher.getDob() %></span>
            </div>
            <div class="info-item">
                <label>Khoa:</label>
                <span><%= teacher.getDepartment() %></span>
            </div>
            <div class="info-item">
                <label>Chuyên ngành:</label>
                <span><%= teacher.getSpecialization() %></span>
            </div>
        </div>
        <div class="form-actions">
            <a href="TeacherController?action=list" class="btn back-btn">Quay lại danh sách giảng viên</a>
        </div>
    </div>
</div>
</body>
</html>
