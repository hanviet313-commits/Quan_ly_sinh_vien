<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page import="dao.StudentDAO, model.Student" %>
<%@ page import="java.util.List" %>

<%
    StudentDAO studentDAO = new StudentDAO();
    List<Student> students = studentDAO.getAllStudents();
%>



<!DOCTYPE html>
<html>
<head>
    <title>Quản lý sinh viên</title>
    <link rel="stylesheet" href="styleadmin.css">
</head>
<body>
<div class="dashboard-container">
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard">Trang chủ</a></li>
            <li><a href="StudentController?action=list" class="active">Quản lý sinh viên</a></li>
            <li><a href="TeacherController?action=list">Quản lý giảng viên</a></li>
            <li><a href="CourseController?action=list">Quản lý khóa học</a></li>
            <li><a href="notifications?action=list" >Quản lý thông báo</a></li>
            <li> <div class="dashboard-links">
    <a href="ChangePassword.jsp" >Đổi mật khẩu</a>
</div></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <div class="main-content">
        <h2>Quản lý sinh viên</h2>
        <!-- Tìm kiếm sinh viên -->
        <form action="StudentController" method="get" class="search-form">
            <input type="hidden" name="action" value="search">
            <input type="text" name="searchQuery" placeholder="Nhập mã sinh viên" required>
            <button type="submit" class="btn add">Tìm kiếm</button>
        </form>
        
<div class="alert-container">
    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">
            ${successMessage}
            <button class="close-btn" onclick="this.parentElement.style.display='none';">&times;</button>
        </div>
    </c:if>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger">
            ${errorMessage}
            <button class="close-btn" onclick="this.parentElement.style.display='none';">&times;</button>
        </div>
    </c:if>
</div>

    
        <!-- Danh sách sinh viên -->
        <table class="styled-table">
            <thead>
                <tr>
                    <th>Mã sinh viên</th>
                    <th>Họ và tên</th>
                    <th>Email</th>
                    <th>Thao tác</th>
                    
                </tr>
            </thead>
            <tbody>
                <% for (Student student : students) { %>
                <tr>
                    <td><%= student.getStudentCode() %></td>
                    <td><%= student.getFullName() %></td>
                    <td><%= student.getEmail() %></td>
                    <td>
                        <a href="StudentController?action=edit&id=<%= student.getId() %>" class="btn edit">Sửa</a>
                        <a href="StudentController?action=delete&id=<%= student.getId() %>"
   onclick="return confirm('Bạn có chắc chắn muốn xóa sinh viên có mã: <%= student.getStudentCode() %> ?');"
   class="btn delete">Xóa</a>
                    </td>
                     
                </tr>
                <% } %>
            </tbody>
        </table>
<div class="form-actions" >
        <li><a href="StudentController?action=studentsWithNoCoursesOrZeroGrades" class="btn back-btn">Danh sách sinh viên không đủ điều kiện</a></li>
    </div>

        <!-- Thêm sinh viên mới -->
        <h2>Thêm sinh viên mới</h2>
        <form action="StudentController" method="post">
            <input type="hidden" name="action" value="add">
            <div class="form-group">
                <label>Tên tài khoản:</label>
                <input type="text" name="username" required>
            </div>
            <div class="form-group">
                <label>Mật khẩu:</label>
                <input type="password" name="password" required>
            </div>
            <div class="form-group">
                <label>Họ và tên:</label>
                <input type="text" name="fullName" required>
            </div>
            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="email" required>
            </div>
            <div class="form-group">
                <label>Số điện thoại:</label>
                <input type="text" name="phone" required>
            </div>
            <div class="form-group">
                <label>Địa chỉ:</label>
                <input type="text" name="address" required>
            </div>
            <div class="form-group">
                <label>Giới tính:</label>
                <input type="text" name="gender" required>
            </div>
            <div class="form-group">
                <label>Ngày sinh:</label>
                <input type="date" name="dob" required>
            </div>
            <div class="form-group">
                <label>Mã sinh viên:</label>
                <input type="text" name="studentCode" required>
            </div>
            <div class="form-group">
                <label>Ngành:</label>
                <input type="text" name="major" required>
            </div>
            <div class="form-group">
                <label>Khoa:</label>
                <input type="text" name="department" required>
            </div>
            <div class="form-group">
                <label>Năm học:</label>
                <input type="number" name="year" required>
            </div>
            <button type="submit" class="btn add">Thêm sinh viên</button>
        </form>
    </div>
</div>
</body>
</html>
