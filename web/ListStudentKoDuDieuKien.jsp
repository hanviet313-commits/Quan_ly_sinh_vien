<%@page import="dao.StudentDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Student" %>
<%@ page import="java.util.List" %>

<%
    StudentDAO studentDAO = new StudentDAO();
    List<Student> students = studentDAO.getStudentsWithNoCoursesOrZeroGrades();
%>
<!DOCTYPE html>
<html>
<head>
    <title>Sinh viên không đăng ký môn học hoặc có điểm 0</title>
    <link rel="stylesheet" href="styleadmin.css">
     <script>
        function toggleSelectAll(source) {
            const checkboxes = document.querySelectorAll('.student-checkbox');
            checkboxes.forEach(checkbox => checkbox.checked = source.checked);
        }

        function confirmDelete() {
            return confirm("Bạn có chắc chắn muốn xóa các sinh viên đã chọn?");
        }
    </script>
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
        <h2>Danh sách sinh viên không đủ điều kiện</h2>
        <form action="StudentController" method="post" onsubmit="return confirmDelete();">
            <input type="hidden" name="action" value="deleteMultiple">
            <table class="styled-table">
                <thead>
                    <tr>
                        <th><input type="checkbox" onclick="toggleSelectAll(this)"> Chọn tất cả</th>
                        <th>Mã sinh viên</th>
                        <th>Họ và tên</th>
                        <th>Email</th>
                        <th>Số điện thoại</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Student student : students) { %>
                        <tr>
                            <td><input type="checkbox" name="studentIds" value="<%= student.getId() %>" class="student-checkbox"></td>
                            <td><%= student.getStudentCode() %></td>
                            <td><%= student.getFullName() %></td>
                            <td><%= student.getEmail() %></td>
                            <td><%= student.getPhone() %></td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
            <button type="submit" class="btn delete">Xóa sinh viên đã chọn</button>
        </form>
    </div>
</body>
</html>
