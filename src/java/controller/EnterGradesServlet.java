/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.EnrollmentDAO;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import model.Grades;

@WebServlet("/EnterGrades")
public class EnterGradesServlet extends HttpServlet {
    private EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    @Override
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    HttpSession session = request.getSession();
    User user = (User) session.getAttribute("user");

    if (user == null || !"teacher".equals(user.getRole())) {
        response.sendRedirect("LoginView.jsp");
        return;
    }

    int courseId = Integer.parseInt(request.getParameter("courseId"));

    // Lấy danh sách sinh viên đã đăng ký khóa học
    List<User> students = enrollmentDAO.getStudentsByCourse(courseId);

    // Lấy danh sách điểm của sinh viên cho khóa học
    List<Grades> gradesList = enrollmentDAO.getGradesByCourse(courseId);

    request.setAttribute("students", students);
    request.setAttribute("gradesList", gradesList);
    request.setAttribute("courseId", courseId);
    request.getRequestDispatcher("/EnterGrades.jsp").forward(request, response);
}

    @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    int courseId  = Integer.parseInt(request.getParameter("courseId"));
    String[] studentIds = request.getParameterValues("studentId");
    String[] grades = request.getParameterValues("grade");



    for (int i = 0; i < studentIds.length; i++) {
        int studentId = Integer.parseInt(studentIds[i]);
        float grade = Float.parseFloat(grades[i]);
        enrollmentDAO.updateGrade(studentId, courseId , grade);
    }

    response.sendRedirect("TeacherController?action=enterGrades&courseId=" + courseId );
}


}
