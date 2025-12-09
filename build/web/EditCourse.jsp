<%@ page import="model.Course" %>
<%@ page import="dao.CourseDAO" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    Course course = (Course) request.getAttribute("course");
    if (course == null) {
        out.println("<h3>Không tìm thấy thông tin khóa học để chỉnh sửa!</h3>");
        return;
    }
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chỉnh sửa khóa học</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Đảm bảo style.css đã được tích hợp -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard">Trang chủ</a></li>
            <li><a href="StudentController?action=list" >Quản lý sinh viên</a></li>
            <li><a href="TeacherController?action=list">Quản lý giảng viên</a></li>
            <li><a href="CourseController?action=list" class="active">Quản lý khóa học</a></li>
            <li><a href="notifications?action=list" >Quản lý thông báo</a></li>
            <li><a href="ChangePassword.jsp" >Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <h2>Chỉnh sửa khóa học</h2>
        <form action="CourseController" method="post" class="form-container">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="<%= course.getCourseId() %>">
            
            <div class="form-group">
                <label>Tên môn học:</label>
                <input type="text" name="courseName" value="<%= course.getCourseName() %>" required>
            </div>
            <div class="form-group">
                <label>Mã lớp học:</label>
                <input type="text" name="courseCode" value="<%= course.getCourseCode() %>" required>
            </div>
            <div class="form-group">
                <label>Số tín chỉ:</label>
                <input type="number" name="credits" value="<%= course.getCredits() %>" required>
            </div>
            <div class="form-group">
                <label>Kỳ học:</label>
                <input type="number" name="semester" value="<%= course.getSemester() %>" required>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn edit">Cập nhật</button>
                <a href="CourseController?action=list" class="btn delete">Hủy</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
