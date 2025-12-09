package controller;

import dao.CourseDAO;
import dao.EnrollmentDAO;
import model.Course;
import model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/RegisterCourse")
public class RegisterCourseServlet extends HttpServlet {
    private CourseDAO courseDAO = new CourseDAO();
    private EnrollmentDAO enrollmentDAO = new EnrollmentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Course> courses = courseDAO.getAllCourses();
        request.setAttribute("courses", courses);
        request.getRequestDispatcher("/RegisterCourse.jsp").forward(request, response);
        
    
    }

    @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    HttpSession session = request.getSession();
    User user = (User) session.getAttribute("user");

    if (user != null && "student".equals(user.getRole())) {
        String action = request.getParameter("action");
        int courseId = Integer.parseInt(request.getParameter("courseId"));
        int studentId = user.getId();

        if ("register".equals(action)) {
            if (enrollmentDAO.isCourseRegistered(studentId, courseId)) {
                request.setAttribute("message", "You have already registered for this course.");
            } else {
                enrollmentDAO.registerCourse(studentId, courseId);
                request.setAttribute("message", "Course registered successfully!");
            }
        } else if ("unregister".equals(action)) {
            enrollmentDAO.unregisterCourse(studentId, courseId);
            request.setAttribute("message", "Course unregistered successfully!");
        }
    }
    response.sendRedirect("RegisterCourse");
}
}
