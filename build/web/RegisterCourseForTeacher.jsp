<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="dao.CourseDAO, dao.TeacherCourseDAO" %>
<%@ page import="model.Course, model.User" %>
<%@ page import="java.util.List" %>

<%
    // Lấy thông tin giảng viên từ session
    User user = (User) session.getAttribute("user");
    if (user == null || !"teacher".equals(user.getRole())) {
        response.sendRedirect("LoginView.jsp");
        return;
    }

    // Tạo đối tượng DAO và lấy danh sách khóa học
    CourseDAO courseDAO = new CourseDAO();
    TeacherCourseDAO teacherCourseDAO = new TeacherCourseDAO();
    List<Course> courses = courseDAO.getAllCourses();
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng ký khóa học giảng dạy</title>
    <link rel="stylesheet" href="styleadmin.css">
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard" >Trang chủ</a></li> 
            <li><a href="notifications?action=view  ">Xem thông báo</a></li>
            <li><a href="TeacherController?action=selectCourseForGrades" >Quản lý điểm</a></li>
            <li><a href="RegisterCourseForTeacher.jsp" class="active">Đăng ký môn dạy</a></li>
            <li><a href="ChangePassword3.jsp" >Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Nội dung chính -->
    <div class="main-content">
        <h2>Đăng ký khóa học giảng dạy</h2>
        <table class="styled-table">
            <thead>
                <tr>
                    <th>Tên môn học</th>
                    <th>Mã lớp học</th>
                    <th>Số tín chỉ</th>
                    <th>Kỳ học</th>
                    <th>Hành động</th>
                </tr>
            </thead>
            <tbody>
                <% if (courses != null && !courses.isEmpty()) {
                    for (Course course : courses) {
                        boolean isAssigned = teacherCourseDAO.isCourseAssigned(user.getId(), course.getCourseId());
                %>
                <tr>
                    <td><%= course.getCourseName() %></td>
                    <td><%= course.getCourseCode() %></td>
                    <td><%= course.getCredits() %></td>
                    <td><%= course.getSemester() %></td>
                    <td>
                        <form method="post" action="RegisterCourseForTeacher">
                            <input type="hidden" name="courseId" value="<%= course.getCourseId() %>">
                            <% if (isAssigned) { %>
                                <button class="btn edit" type="submit" name="action" value="unregister">Hủy đăng ký</button>
                            <% } else { %>
                                <button class="btn edit" type="submit" name="action" value="register">Đăng ký</button>
                            <% } %>
                        </form>
                    </td>
                </tr>
                <% }
                } else { %>
                <tr>
                    <td colspan="5">Không có khóa học nào khả dụng</td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
