<%@ page import="model.Student" %>
<%@ page import="model.User" %>
<%@ page import="dao.StudentDAO" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    // Lấy đối tượng Student từ attribute được truyền từ StudentController
    Student student = (Student) request.getAttribute("student");
    if (student == null) {
        out.println("<h3>No student found to edit</h3>");
        return;
    }
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Student</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Đảm bảo style.css đã được tích hợp -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard">Trang chủ</a></li>
            <li><a href="StudentController?action=list" class="active">Quản lý sinh viên</a></li>
            <li><a href="TeacherController?action=list">Quản lý giảng viên</a></li>
            <li><a href="CourseController?action=list">Quản lý khóa học</a></li>
            <li><a href="notifications?action=list" >Quản lý thông báo</a></li>
            <li><a href="ChangePassword.jsp" >Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <h2>Chỉnh sửa thông tin sinh viên</h2>
        <form action="StudentController" method="post" class="form-container">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="<%= student.getId() %>">
            
            <div class="form-group">
                <label>Username:</label>
                <input type="text" name="username" value="<%= student.getUsername() %>" required>
            </div>
            <div class="form-group">
                <label>Full Name:</label>
                <input type="text" name="fullName" value="<%= student.getFullName() %>" required>
            </div>
            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="email" value="<%= student.getEmail() %>" required>
            </div>
            <div class="form-group">
                <label>Phone:</label>
                <input type="text" name="phone" value="<%= student.getPhone() %>" required>
            </div>
            <div class="form-group">
                <label>Address:</label>
                <input type="text" name="address" value="<%= student.getAddress() %>" required>
            </div>
            <div class="form-group">
                <label>Gender:</label>
                <input type="text" name="gender" value="<%= student.getGender() %>" required>
            </div>
            <div class="form-group">
                <label>Date of Birth:</label>
                <input type="date" name="dob" value="<%= student.getDob() %>" required>
            </div>
            <div class="form-group">
                <label>Student Code:</label>
                <input type="text" name="studentCode" value="<%= student.getStudentCode() %>" required>
            </div>
            <div class="form-group">
                <label>Major:</label>
                <input type="text" name="major" value="<%= student.getMajor() %>" required>
            </div>
            <div class="form-group">
                <label>Department:</label>
                <input type="text" name="department" value="<%= student.getDepartment() %>" required>
            </div>
            <div class="form-group">
                <label>Year:</label>
                <input type="number" name="year" value="<%= student.getYear() %>" required>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn edit">Cập nhật</button>
                <a href="StudentController?action=list" class="btn delete">Quay lại</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
