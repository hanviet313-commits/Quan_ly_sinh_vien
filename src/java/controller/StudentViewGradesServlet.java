/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.EnrollmentDAO;
import model.Grades;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;


   @WebServlet("/ViewGrades")
public class StudentViewGradesServlet extends HttpServlet {
    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null || !"student".equals(user.getRole())) {
            response.sendRedirect("LoginView.jsp");
            return;
        }

        int studentId = user.getId();
        List<Grades> studentGradesList = enrollmentDAO.getGradesByStudent(studentId);

        request.setAttribute("studentGradesList", studentGradesList);
        request.getRequestDispatcher("/ViewGrades.jsp").forward(request, response);
    }
}


