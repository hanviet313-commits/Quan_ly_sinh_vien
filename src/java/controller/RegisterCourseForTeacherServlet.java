package controller;

import dao.CourseDAO;
import dao.TeacherCourseDAO;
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

@WebServlet("/RegisterCourseForTeacher")
public class RegisterCourseForTeacherServlet extends HttpServlet {
    private CourseDAO courseDAO = new CourseDAO();
    private TeacherCourseDAO teacherCourseDAO = new TeacherCourseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy danh sách các khóa học
        List<Course> courses = courseDAO.getAllCourses();
        request.setAttribute("courses", courses);
        request.getRequestDispatcher("/RegisterCourseForTeacher.jsp").forward(request, response);
    }

    @Override
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    HttpSession session = request.getSession();
    User user = (User) session.getAttribute("user");

    if (user != null && "teacher".equals(user.getRole())) {
        String action = request.getParameter("action");
        int courseId = Integer.parseInt(request.getParameter("courseId"));
        int teacherId = user.getId();

        if ("register".equals(action)) {
             if (teacherCourseDAO.isCourseAlreadyAssigned(courseId)) {
                request.setAttribute("message", "This course is already assigned to another teacher.");
             }else if (teacherCourseDAO.isCourseAssigned(teacherId, courseId)) {
                request.setAttribute("message", "You have already assigned to this course.");
            } else {
                teacherCourseDAO.assignCourse(teacherId, courseId);
                request.setAttribute("message", "Course assigned successfully!");
            }
        } else if ("unregister".equals(action)) {
            teacherCourseDAO.unregisterTeachingCourse(teacherId, courseId);
            request.setAttribute("message", "Course unassigned successfully!");
        }
    }
    response.sendRedirect("RegisterCourseForTeacher");
}

}