<%@page import="dao.CourseDAO, dao.EnrollmentDAO"%>
<%@page contentType="text/html;charset=UTF-8" language="java"%>
<%@page import="java.util.*, model.Course, model.User"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng ký khóa học</title>
    <link rel="stylesheet" href="styleadmin.css"> <!-- Đảm bảo sử dụng CSS của admin -->
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <div class="sidebar">
        <h2>Menu</h2>
        <ul>
            <li><a href="Dashboard" >Trang chủ</a></li>
            <li><a href="notifications?action=view" >Xem thông báo</a></li>
            <li><a href="RegisterCourse.jsp" class="active">Đăng ký khóa học</a></li>
            <li><a href="ViewGrades">Xem điểm</a></li>
            <li><a href="ChangePassword2.jsp">Đổi mật khẩu</a></li>
            <li><a href="LoginView.jsp">Đăng xuất</a></li>
        </ul>
    </div>

    <!-- Nội dung chính -->
    <div class="main-content">
        <h2>Đăng ký khóa học</h2>
        <%
            User user = (User) session.getAttribute("user");
            if (user == null || !"student".equals(user.getRole())) {
                out.println("<h2>Vui lòng đăng nhập để đăng ký khóa học.</h2>");
                return;
            }

            CourseDAO courseDAO = new CourseDAO();
            EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
            List<Course> courses = courseDAO.getAllCourses();
        %>

        <div class="table-container">
            <table class="styled-table">
                <thead>
                    <tr>
                        <th>Tên môn học</th>
                        <th>Mã lớp học</th>
                        <th>Số tín chỉ</th>
                        <th>Kỳ học</th>
                        <th>Thao tác</th>
                    </tr>
                </thead>
                <tbody>
                    <% if (courses != null && !courses.isEmpty()) {
                        for (Course course : courses) {
                            boolean isRegistered = enrollmentDAO.isCourseRegistered(user.getId(), course.getCourseId());
                    %>
                    <tr>
                        <td><%= course.getCourseName() %></td>
                        <td><%= course.getCourseCode() %></td>
                        <td><%= course.getCredits() %></td>
                        <td><%= course.getSemester() %></td>
                        <td>
                            <form method="post" action="RegisterCourse">
                                <input type="hidden" name="courseId" value="<%= course.getCourseId() %>">
                                <% if (isRegistered) { %>
                                <button class="btn delete" type="submit" name="action" value="unregister">Hủy đăng ký</button>
                                <% } else { %>
                                <button class="btn edit" type="submit" name="action" value="register">Đăng ký</button>
                                <% } %>
                            </form>
                        </td>
                    </tr>
                    <% }
                    } else { %>
                    <tr>
                        <td colspan="5">Không có khóa học nào</td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>
