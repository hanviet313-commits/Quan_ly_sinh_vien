<%@ page import="model.Teacher" %>
<%@ page import="dao.TeacherDAO" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<% 
    Teacher teacher = (Teacher) request.getAttribute("teacher");
    if (teacher == null) {
        out.println("<h3>Không tìm thấy thông tin giảng viên để chỉnh sửa</h3>");
        return;
    }
%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chỉnh sửa thông tin giảng viên</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Đảm bảo styleadmin.css được kết nối -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard">Trang chủ</a></li>
            <li><a href="StudentController?action=list" >Quản lý sinh viên</a></li>
            <li><a href="TeacherController?action=list" class="active">Quản lý giảng viên</a></li>
            <li><a href="CourseController?action=list">Quản lý khóa học</a></li>
            <li><a href="notifications?action=list" >Quản lý thông báo</a></li>
            <li><a href="ChangePassword.jsp" >Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <h2>Chỉnh sửa thông tin giảng viên</h2>
        <form action="TeacherController" method="post" class="form-container">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="<%= teacher.getId() %>">

            <div class="form-group">
                <label>Tên đăng nhập:</label>
                <input type="text" name="username" value="<%= teacher.getUsername() %>" required>
            </div>
            <div class="form-group">
                <label>Họ và tên:</label>
                <input type="text" name="fullName" value="<%= teacher.getFullName() %>" required>
            </div>
            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="email" value="<%= teacher.getEmail() %>" required>
            </div>
            <div class="form-group">
                <label>Số điện thoại:</label>
                <input type="text" name="phone" value="<%= teacher.getPhone() %>" required>
            </div>
            <div class="form-group">
                <label>Địa chỉ:</label>
                <input type="text" name="address" value="<%= teacher.getAddress() %>" required>
            </div>
            <div class="form-group">
                <label>Giới tính:</label>
                <input type="text" name="gender" value="<%= teacher.getGender() %>" required>
            </div>
            <div class="form-group">
                <label>Ngày sinh:</label>
                <input type="date" name="dob" value="<%= teacher.getDob() %>" required>
            </div>
            <div class="form-group">
                <label>Mã giảng viên:</label>
                <input type="text" name="teacherCode" value="<%= teacher.getTeacherCode() %>" required>
            </div>
            <div class="form-group">
                <label>Khoa:</label>
                <input type="text" name="department" value="<%= teacher.getDepartment() %>" required>
            </div>
            <div class="form-group">
                <label>Chuyên ngành:</label>
                <input type="text" name="specialization" value="<%= teacher.getSpecialization() %>" required>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn edit">Cập nhật</button>
                <a href="TeacherController?action=list" class="btn delete">Quay lại</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
