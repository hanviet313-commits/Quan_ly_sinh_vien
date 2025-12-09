package controller;

import dao.EnrollmentDAO;
import dao.TeacherCourseDAO;
import dao.TeacherDAO;
import model.Teacher;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import javax.servlet.annotation.WebServlet;
import model.Course;
import model.Grades;
import model.User;
@WebServlet("/TeacherController")
public class TeacherController extends HttpServlet {
    private final TeacherDAO teacherDAO = new TeacherDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");

        if ("delete".equals(action)) {
    int teacherId = Integer.parseInt(request.getParameter("id"));

    // Kiểm tra nếu xóa thành công
    boolean isDeleted = teacherDAO.deleteTeacher(teacherId);

    if (isDeleted) {
        request.setAttribute("successMessage", "Xóa giảng viên thành công!");
    } else {
        request.setAttribute("errorMessage", "Xóa giảng viên thất bại! Giảng viên vẫn đang đăng ký môn dạy.");
    }

    // Chuyển tiếp đến trang danh sách giảng viên
    request.getRequestDispatcher("ManageTeachers.jsp").forward(request, response);


        } else if ("edit".equals(action)) {
            int teacherId = Integer.parseInt(request.getParameter("id"));
            Teacher teacher = teacherDAO.getTeacherById(teacherId);
            request.setAttribute("teacher", teacher);
            request.getRequestDispatcher("EditTeacher.jsp").forward(request, response);
        } else if ("list".equals(action) || action == null) {
            List<Teacher> teachers = teacherDAO.getAllTeachers();
            request.setAttribute("teachers", teachers);
            request.getRequestDispatcher("ManageTeachers.jsp").forward(request, response);
        } else if ("search".equals(action)) {
            String teacherCode = request.getParameter("searchQuery");
            Teacher teacher = teacherDAO.getTeacherByCode(teacherCode);
            if (teacher != null) {
                request.setAttribute("teacher", teacher);
                request.getRequestDispatcher("ViewTeacher.jsp").forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Teacher not found");
                request.getRequestDispatcher("ManageTeachers.jsp").forward(request, response);
            }
        } else if ("selectCourseForGrades".equals(action)) {
            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("user");

            if (user != null && "teacher".equals(user.getRole())) {
                int teacherId = user.getId();
                TeacherCourseDAO teacherCourseDAO = new TeacherCourseDAO();
                List<Course> teacherCourses = teacherCourseDAO.getCoursesByTeacher(teacherId);
                request.setAttribute("courses", teacherCourses);
                request.getRequestDispatcher("SelectCourseForGrades.jsp").forward(request, response);
            } else {
                response.sendRedirect("LoginView.jsp?error=Session expired");
            }
        } else if ("enterGrades".equals(action)) {
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
            List<User> students = enrollmentDAO.getStudentsByCourse(courseId);
            List<Grades> gradesList = enrollmentDAO.getGradesByCourse(courseId);

            request.setAttribute("students", students);
            request.setAttribute("gradesList", gradesList);
            request.setAttribute("courseId", courseId);
            request.getRequestDispatcher("EnterGrades.jsp").forward(request, response);
        } else if ("dashboard".equals(action)) {
            HttpSession session = request.getSession();
            Teacher teacher = (Teacher) session.getAttribute("teacher");
            if (teacher == null) {
                response.sendRedirect("LoginView.jsp?error=Session expired");
                return;
            }
            request.setAttribute("teacher", teacher);
            request.getRequestDispatcher("TeacherDashboard.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            addTeacher(request, response);
        } else if ("update".equals(action)) {
            updateTeacher(request, response);
        }
    }

    private void addTeacher(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String fullName = request.getParameter("fullName");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String address = request.getParameter("address");
            String gender = request.getParameter("gender");
            String dob = request.getParameter("dob");
            String teacherCode = request.getParameter("teacherCode");
            String department = request.getParameter("department");
            String specialization = request.getParameter("specialization");

            Teacher teacher = new Teacher(0, username, password, fullName, email, phone, address, gender, dob, teacherCode, department, specialization);
            teacherDAO.addTeacher(teacher);
            response.sendRedirect("TeacherController?action=list");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error adding teacher.");
        }
    }

    private void updateTeacher(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            int teacherId = Integer.parseInt(request.getParameter("id"));
            String username = request.getParameter("username");
            String fullName = request.getParameter("fullName");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String address = request.getParameter("address");
            String gender = request.getParameter("gender");
            String dob = request.getParameter("dob");
            String teacherCode = request.getParameter("teacherCode");
            String department = request.getParameter("department");
            String specialization = request.getParameter("specialization");

            Teacher teacher = new Teacher(teacherId, username, null, fullName, email, phone, address, gender, dob, teacherCode, department, specialization);
            teacherDAO.updateTeacher(teacher);
            response.sendRedirect("TeacherController?action=list");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error updating teacher.");
        }
    }
}
