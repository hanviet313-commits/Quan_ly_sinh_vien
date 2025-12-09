/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.StudentDAO;
import dao.TeacherDAO;
import dao.UserDAO;
import model.Student;
import model.Teacher;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/Dashboard")
public class DashboardServlet extends HttpServlet {
    private final StudentDAO studentDAO = new StudentDAO();
    private final TeacherDAO teacherDAO = new TeacherDAO();
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("LoginView.jsp");
            return;
        }

        String role = user.getRole();
        switch (role) {
            case "student" -> {
                // Lấy thông tin sinh viên
                Student student = studentDAO.getStudentById(user.getId());
                if (student != null) {
                    request.setAttribute("student", student);
                    request.getRequestDispatcher("StudentDashboard.jsp").forward(request, response);
                } else {
                    response.sendRedirect("LoginView.jsp?error=Student not found.");
                }
            }
            case "teacher" -> {
                // Lấy thông tin giảng viên
                Teacher teacher = teacherDAO.getTeacherById(user.getId());
                if (teacher != null) {
                    request.setAttribute("teacher", teacher);
                    request.getRequestDispatcher("TeacherDashboard.jsp").forward(request, response);
                } else {
                    response.sendRedirect("LoginView.jsp?error=Teacher not found.");
                }
            }
            case "admin" -> {
                // Lấy thông tin admin (từ UserDAO)
                User admin = userDAO.getUserById(user.getId());
                if (admin != null) {
                    request.setAttribute("admin", admin);
                    request.getRequestDispatcher("AdminDashboard.jsp").forward(request, response);
                } else {
                    response.sendRedirect("LoginView.jsp?error=Admin not found.");
                }
            }
            default -> response.sendRedirect("LoginView.jsp?error=Invalid role.");
        }
    }
}
