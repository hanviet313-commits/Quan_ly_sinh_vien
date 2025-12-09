<%@ page import="java.util.*, model.User, model.Grades" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    List<User> students = (List<User>) request.getAttribute("students");
    List<Grades> gradesList = (List<Grades>) request.getAttribute("gradesList");
    int courseId = (int) request.getAttribute("courseId");

    if (students == null || students.isEmpty()) {
%>
    <h3>Không có sinh viên nào đăng ký khóa học này.</h3>
    <a href="TeacherController?action=selectCourseForGrades">Quay lại</a>
<% return; } %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Nhập điểm</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Đảm bảo file CSS đã được tích hợp -->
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
            <li><a href="RegisterCourseForTeacher.jsp" >Đăng ký môn dạy</a></li>
            <li> <div class="dashboard-links">
    <a href="ChangePassword3.jsp" >Đổi mật khẩu</a>
</div></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Main Content -->
    <div class="main-content">
        <h2>Nhập điểm cho khóa học ID: <%= courseId %></h2>
        <form method="post" action="EnterGrades" class="form-container">
            <input type="hidden" name="courseId" value="<%= courseId %>">
            <table class="styled-table">
                <thead>
                    <tr>
                        <th>ID Sinh viên</th>
                        <th>Họ và tên</th>
                        <th>Điểm</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        for (User student : students) {
                            // Tìm kiếm điểm của sinh viên hiện tại trong danh sách gradesList
                            float gradeValue = 0;
                            for (Grades grade : gradesList) {
                                if (grade.getStudentId() == student.getId()) {
                                    gradeValue = grade.getGrade();
                                    break;
                                }
                            }
                    %>
                    <tr>
                        <td><%= student.getId() %></td>
                        <td><%= student.getFullName() %></td>
                        <td>
                            <input type="hidden" name="studentId" value="<%= student.getId() %>">
                            <input type="number" name="grade" value="<%= gradeValue %>" step="0.1" min="0" max="10" required>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
            <div class="form-actions">
                <button type="submit" class="btn edit">Lưu điểm</button>
                <a href="TeacherController?action=selectCourseForGrades" class="btn delete">Quay lại</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
