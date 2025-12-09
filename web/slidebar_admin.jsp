<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String role = (String) session.getAttribute("role");
    String email = (String) session.getAttribute("email");

    if (role == null || !"Admin".equals(role)) {
        response.sendRedirect("LoginView.jsp"); // Kiểm tra quyền truy cập
    }
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sidebar Admin</title>
    <link rel="stylesheet" href="styleadmin.css">
</head>
<body>
    <div class="sidebar">
        <!-- Tiêu đề Sidebar -->
        <div class="sidebar-header">
            ADMIN MANAGEMENT SYSTEM
        </div>

        <!-- Trang chủ -->
        <a href="Dashboard" class="menu-item">🏠 Trang chủ</a>

        <!-- Quản lý sinh viên -->
        <button class="dropdown-btn">
            🎓 Quản lý sinh viên
            <span class="toggle-icon">➤</span>
        </button>
        <div class="submenu">
            <a href="StudentController?action=list">Danh sách sinh viên</a>
            <a href="StudentController?action=studentsWithNoCoursesOrZeroGrades">Sinh viên không đủ điều kiện</a>
        </div>

        <!-- Quản lý giảng viên -->
        <button class="dropdown-btn">
            📋 Quản lý giảng viên
            <span class="toggle-icon">➤</span>
        </button>
        <div class="submenu">
            <a href="TeacherController?action=list">Danh sách giảng viên</a>
            <a href="add_teacher.jsp">Thêm giảng viên</a>
        </div>

        <!-- Quản lý khóa học -->
        <button class="dropdown-btn">
            📚 Quản lý khóa học
            <span class="toggle-icon">➤</span>
        </button>
        <div class="submenu">
            <a href="CourseController?action=list">Danh sách khóa học</a>
            <a href="add_course.jsp">Thêm khóa học</a>
        </div>

        <!-- Quản lý thông báo -->
        <button class="dropdown-btn">
            🔔 Quản lý thông báo
            <span class="toggle-icon">➤</span>
        </button>
        <div class="submenu">
            <a href="add_notification.jsp">Thêm thông báo</a>
            <a href="notifications?action=list">Danh sách thông báo</a>
        </div>

        <!-- Tài khoản -->
        <button class="dropdown-btn">
            👤 Tài khoản
            <span class="toggle-icon">➤</span>
        </button>
        <div class="submenu">
            <a href="editProfile.jsp">Chỉnh sửa tài khoản</a>
            <a href="ChangePassword.jsp">Đổi mật khẩu</a>
        </div>

        <!-- Đăng xuất -->
        <a href="LoginView.jsp" class="menu-item">🚪 Đăng xuất</a>
    </div>

<script src="script.js"></script>
</body>
</html>
