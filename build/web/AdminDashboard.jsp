<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.User" %>

<%
    User admin = (User) request.getAttribute("admin");
    if (admin == null) {
        out.println("<h2>Error: Unable to load admin information.</h2>");
        return;
    }
%>
<link rel="stylesheet" href="styleadmin.css">
<div class="dashboard-container">
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <ul>
            <li><a href="Dashboard" class="active">Trang chủ</a></li>
            <li><a href="StudentController?action=list" >Quản lý sinh viên</a></li>
            <li><a href="TeacherController?action=list">Quản lý giảng viên</a></li>
            <li><a href="CourseController?action=list">Quản lý khóa học</a></li>
            <li><a href="notifications?action=list" >Quản lý thông báo</a></li>
            <li><a href="ChangePassword.jsp" >Đổi mật khẩu</a></li>
            
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <div class="main-content">
        <h2>Trang chủ</h2>
        <div class="info-container">
            <div class="info-item">
                <label>Họ và tên:</label>
                <span><%= admin.getFullName() %></span>
            </div>
            <div class="info-item">
                <label>Email:</label>
                <span><%= admin.getEmail() %></span>
            </div>
            <div class="info-item">
                <label>Số điện thoại:</label>
                <span><%= admin.getPhone() %></span>
            </div>
            <div class="info-item">
                <label>Địa chỉ:</label>
                <span><%= admin.getAddress() %></span>
            </div>
        </div>
    </div>
</div>
