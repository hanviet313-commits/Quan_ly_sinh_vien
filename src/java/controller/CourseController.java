/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.CourseDAO;
import model.Course;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import javax.servlet.annotation.WebServlet;
@WebServlet("/CourseController")
public class CourseController extends HttpServlet {
    private CourseDAO courseDAO = new CourseDAO();
    private int courseId;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");

        if ("delete".equals(action)) {
            int courseId = Integer.parseInt(request.getParameter("id"));
            courseDAO.deleteCourse(courseId);
            response.sendRedirect("CourseController?action=list");
        } else if ("edit".equals(action)) {
            int courseId = Integer.parseInt(request.getParameter("id"));
            Course course = courseDAO.getCourseById(courseId);
            request.setAttribute("course", course);
            request.getRequestDispatcher("EditCourse.jsp").forward(request, response);
        } else if ("list".equals(action) || action == null) {
            List<Course> courses = courseDAO.getAllCourses();
            request.setAttribute("courses", courses);
            request.getRequestDispatcher("ManageCourses.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            String courseName = request.getParameter("courseName");
            String courseCode = request.getParameter("courseCode");
            int credits = Integer.parseInt(request.getParameter("credits"));
            int semester = Integer.parseInt(request.getParameter("semester"));

            Course course = new Course(0,courseName, courseCode, credits, semester);
            courseDAO.addCourse(course);
            response.sendRedirect("ManageCourses.jsp");
        } else if ("update".equals(action)) {
            int courseId = Integer.parseInt(request.getParameter("id"));
            String courseName = request.getParameter("courseName");
            String courseCode = request.getParameter("courseCode");
            int credits = Integer.parseInt(request.getParameter("credits"));
            int semester = Integer.parseInt(request.getParameter("semester"));

            Course course = new Course(courseId, courseName, courseCode, credits, semester);

            courseDAO.updateCourse(course);
            response.sendRedirect("CourseController?action=list");
        }
    }
}
