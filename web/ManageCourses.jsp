<%@ page import="dao.CourseDAO, model.Course" %>
<%@ page import="java.util.List" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    CourseDAO courseDAO = new CourseDAO();
    List<Course> courses = courseDAO.getAllCourses();
%>

<!DOCTYPE html>
<html>
<head>
    <title>Quản lý khóa học</title>
    <link rel="stylesheet" href="styleadmin.css">
</head>
<body>
<div class="dashboard-container">
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <ul>
            <li><a href="Dashboard" >Trang chủ</a></li>
            <li><a href="StudentController?action=list" >Quản lý sinh viên</a></li>
            <li><a href="TeacherController?action=list">Quản lý giảng viên</a></li>
            <li><a href="CourseController?action=list" class="active">Quản lý khóa học</a></li>
            <li><a href="notifications?action=list" >Quản lý thông báo</a></li>
            <li><a href="ChangePassword.jsp" >Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <div class="main-content">
        <h2>Quản lý khóa học</h2>

        <!-- Danh sách khóa học -->
        <table class="styled-table">
            <thead>
                <tr>
                    <th>Mã lớp học</th>
                    <th>Tên môn học</th>
                    <th>Số tín chỉ</th>
                    <th>Kỳ học</th>
                    <th>Thao tác</th>
                </tr>
            </thead>
            <tbody>
                <% for (Course course : courses) { %>
                <tr>
                    <td><%= course.getCourseCode() %></td>
                    <td><%= course.getCourseName() %></td>
                    <td><%= course.getCredits() %></td>
                    <td><%= course.getSemester() %></td>
                    <td>
                        <a href="CourseController?action=edit&id=<%= course.getCourseId() %>" class="btn edit">Sửa</a>
                        <a href="CourseController?action=delete&id=<%= course.getCourseId() %>" class="btn delete">Xóa</a>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>

        <!-- Thêm khóa học mới -->
        <h2>Thêm khóa học mới</h2>
        <form action="CourseController" method="post">
            <input type="hidden" name="action" value="add">
            <div class="form-group">
                <label>Tên khóa học:</label>
                <input type="text" name="courseName" required>
            </div>
            <div class="form-group">
                <label>Mã khóa học:</label>
                <input type="text" name="courseCode" required>
            </div>
            <div class="form-group">
                <label>Số tín chỉ:</label>
                <input type="number" name="credits" required>
            </div>
            <div class="form-group">
                <label>Kỳ học:</label>
                <input type="number" name="semester" required>
            </div>
            <button type="submit" class="btn add">Thêm khóa học</button>
        </form>
    </div>
</div>
</body>
</html>
