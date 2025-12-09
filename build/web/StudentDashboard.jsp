<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Student" %>

<%
    Student student = (Student) request.getAttribute("student");
    if (student == null) {
        out.println("<h2>Error: Unable to load student information.</h2>");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Trang chủ - Sinh viên</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Ensure consistent styling -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard" class="active">Trang chủ</a></li>
            <li><a href="notifications?action=view">Xem thông báo</a></li>
            <li><a href="RegisterCourse.jsp">Đăng ký khóa học</a></li>
            <li><a href="ViewGrades">Xem điểm</a></li>
            <li><a href="ChangePassword2.jsp">Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <h2>Thông tin sinh viên</h2>
        <div class="info-container">
            <div class="info-item">
                <label>Mã sinh viên:</label>
                <span><%=  student.getStudentCode() %></span>
            </div>
            <div class="info-item">
                <label>Họ và tên:</label>
                <span><%=  student.getFullName() %></span>
            </div>
            <div class="info-item">
                <label>Ngày sinh:</label>
                <span><%=  student.getDob() %></span>
            </div>
            <div class="info-item">
                <label>Giới tính:</label>
                <span><%=  student.getGender() %></span>
            </div>
            <div class="info-item">
                <label>Email:</label>
                <span><%=  student.getEmail() %></span>
            </div>
            <div class="info-item">
                <label>Số điện thoại:</label>
                <span><%=  student.getPhone() %></span>
            </div>
            <div class="info-item">
                <label>Ngành:</label>
                <span><%=  student.getMajor() %></span>
            </div>
            <div class="info-item">
                <label>Khoa:</label>
                <span><%=  student.getDepartment() %></span>
            </div>
            <div class="info-item">
                <label>Địa chỉ:</label>
                <span><%=  student.getAddress() %></span>
            </div>
            <div class="info-item">
                <label>Năm học:</label>
                <span><%=  student.getYear() %></span>
            </div>
            
        </div>
       
</body>
</html>
