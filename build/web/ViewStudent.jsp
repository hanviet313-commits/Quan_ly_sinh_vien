<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="dao.StudentDAO" %>
<%@ page import="model.Student" %>

<%
    Student student = (Student) request.getAttribute("student");
    if (student == null) {
        out.println("<h2>Student not found</h2>");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Details</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Link đến file CSS -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard">Trang chủ</a></li>
            <li><a href="StudentController?action=list" class="active">Quản lý sinh viên</a></li>
            <li><a href="TeacherController?action=list" >Quản lý giảng viên</a></li>
            <li><a href="CourseController?action=list">Quản lý khóa học</a></li>
            <li><a href="notifications?action=list" >Quản lý thông báo</a></li>
            <li><a href="ChangePassword.jsp" >Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <h2>Chi tiết sinh viên</h2>
        <div class="info-container">
            <div class="info-item">
                <label>Mã sinh viên:</label>
                <span><%= student.getStudentCode() %></span>
            </div>
            <div class="info-item">
                <label>Họ và tên:</label>
                <span><%= student.getFullName() %></span>
            </div>
            <div class="info-item">
                <label>Email:</label>
                <span><%= student.getEmail() %></span>
            </div>
            <div class="info-item">
                <label>Số điện thoại:</label>
                <span><%= student.getPhone() %></span>
            </div>
            <div class="info-item">
                <label>Địa chỉ:</label>
                <span><%= student.getAddress() %></span>
            </div>
            <div class="info-item">
                <label>Giới tính:</label>
                <span><%= student.getGender() %></span>
            </div>
            <div class="info-item">
                <label>Ngày sinh:</label>
                <span><%= student.getDob() %></span>
            </div>
            <div class="info-item">
                <label>Ngành:</label>
                <span><%= student.getMajor() %></span>
            </div>
            <div class="info-item">
                <label>Khoa:</label>
                <span><%= student.getDepartment() %></span>
            </div>
            <div class="info-item">
                <label>Năm học:</label>
                <span><%= student.getYear() %></span>
            </div>
        </div>
        <div class="form-actions">
            <a href="StudentController?action=list" class="btn back-btn">Quay lại danh sách sinh viên</a>
        </div>
            <div class="form-actions">
           
        </div>
            <a href="StudentController?action=edit&id=<%= student.getId() %>" class="btn edit">Sửa</a>
<a href="StudentController?action=delete&id=<%= student.getId() %>"
   onclick="return confirm('Bạn có chắc chắn muốn xóa sinh viên có mã: <%= student.getStudentCode() %> ?');"
   class="btn delete">Xóa</a>

    </div>
</div>
</body>
</html>
