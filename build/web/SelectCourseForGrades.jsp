<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Course" %>
<%
    List<Course> courses = (List<Course>) request.getAttribute("courses");
    if (courses == null || courses.isEmpty()) {
%>
    <h3>Không có khóa học nào để nhập điểm.</h3>
    <a href="Dashboard" class="btn delete">Quay lại Trang chủ</a>
<% return; } %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Chọn khóa học</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Liên kết đến file CSS -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
         <ul>
            <li><a href="Dashboard" >Trang chủ</a></li>
            <li><a href="notifications?action=view">Xem thông báo</a></li>
            <li><a href="TeacherController?action=selectCourseForGrades" class="active">Quản lý điểm</a></li>
            <li><a href="RegisterCourseForTeacher.jsp">Đăng ký môn dạy</a></li>
            <li><a href="ChangePassword3.jsp" >Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>
        

    <!-- Main Content -->
    <div class="main-content">
        <h2>Chọn khóa học để nhập điểm</h2>
        <table class="styled-table">
            <thead>
                <tr>
                    <th>Tên môn học</th>
                    <th>Mã lớp học</th>
                    <th>Hành động</th>
                </tr>
            </thead>
            <tbody>
                <% for (Course course : courses) { %>
                <tr>
                    <td><%= course.getCourseName() %></td>
                    <td><%= course.getCourseCode() %></td>
                    <td>
                        <a href="TeacherController?action=enterGrades&courseId=<%= course.getCourseId() %>" class="btn edit">Nhập điểm</a>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
