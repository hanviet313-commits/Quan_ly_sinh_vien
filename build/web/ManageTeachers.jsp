<%@ page import="dao.TeacherDAO, model.Teacher" %>
<%@ page import="java.util.List" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    TeacherDAO teacherDAO = new TeacherDAO();
    List<Teacher> teachers = teacherDAO.getAllTeachers();
%>

<!DOCTYPE html>
<html>
<head>
    <title>Quản lý giáo viên</title>
    <link rel="stylesheet" href="styleadmin.css">
</head>
<body>
<div class="dashboard-container">
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard">Trang chủ</a></li>
            <li><a href="StudentController?action=list">Quản lý sinh viên</a></li>
            <li><a href="TeacherController?action=list" class="active">Quản lý giảng viên</a></li>
            <li><a href="CourseController?action=list">Quản lý khóa học</a></li>
            <li><a href="notifications?action=list" >Quản lý thông báo</a></li>
            <li> <div class="dashboard-links">
    <a href="ChangePassword.jsp" >Đổi mật khẩu</a>
</div></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <div class="main-content">
        <h2>Quản lý giáo viên</h2>
        <!-- Tìm kiếm giáo viên -->
        <form action="TeacherController" method="get" class="search-form">
            <input type="hidden" name="action" value="search">
            <input type="text" name="searchQuery" placeholder="Nhập mã giáo viên" required>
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


        
        <!-- Danh sách giáo viên -->
        <table class="styled-table">
            <thead>
                <tr>
                    <th>Mã giáo viên</th>
                    <th>Họ và tên</th>
                    <th>Email</th>
                    <th>Khoa</th>
                    <th>Chuyên ngành</th>
                    <th>Thao tác</th>
                </tr>
            </thead>
            <tbody>
                <% for (Teacher teacher : teachers) { %>
                <tr>
                    <td><%= teacher.getTeacherCode() %></td>
                    <td><%= teacher.getFullName() %></td>
                    <td><%= teacher.getEmail() %></td>
                    <td><%= teacher.getDepartment() %></td>
                    <td><%= teacher.getSpecialization() %></td>
                    <td>
                        <a href="TeacherController?action=edit&id=<%= teacher.getId() %>" class="btn edit">Sửa</a>
                        <a href="TeacherController?action=delete&id=<%= teacher.getId() %>" class="btn delete">Xóa</a>
                    </td>
                </tr>
                <% } %>
            </tbody>
        </table>

        <!-- Thêm giáo viên mới -->
        <h2>Thêm giáo viên mới</h2>
        <form action="TeacherController" method="post">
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
                <label>Mã giáo viên:</label>
                <input type="text" name="teacherCode" required>
            </div>
            <div class="form-group">
                <label>Khoa:</label>
                <input type="text" name="department" required>
            </div>
            <div class="form-group">
                <label>Chuyên ngành:</label>
                <input type="text" name="specialization" required>
            </div>
            <button type="submit" class="btn add">Thêm giáo viên</button>
        </form>
    </div>
</div>
</body>
</html>
