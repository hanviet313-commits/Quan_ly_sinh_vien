package controller;

import dao.StudentDAO;
import model.Student;
import model.User;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import javax.servlet.annotation.WebServlet;
@WebServlet("/StudentController")
public class StudentController extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");

        if ("delete".equals(action)) {
    int studentId = Integer.parseInt(request.getParameter("id"));

    // Kiểm tra nếu xóa thành công
    boolean isDeleted = studentDAO.deleteStudent(studentId);

    if (isDeleted) {
        request.setAttribute("successMessage", "Xóa sinh viên thành công!");
    } else {
        request.setAttribute("errorMessage", "Xóa sinh viên thất bại!");
    }

    // Chuyển tiếp đến trang danh sách sinh viên
    request.getRequestDispatcher("ManageStudents.jsp").forward(request, response);


        } else if ("edit".equals(action)) {
            int studentId = Integer.parseInt(request.getParameter("id"));
            Student student = studentDAO.getStudentById(studentId);
            request.setAttribute("student", student);
            request.getRequestDispatcher("EditStudent.jsp").forward(request, response);
        } else if ("list".equals(action) || action == null) {
            List<Student> students = studentDAO.getAllStudents();
            request.setAttribute("students", students);
            request.getRequestDispatcher("ManageStudents.jsp").forward(request, response);
        } else if ("search".equals(action)) {
            String studentCode = request.getParameter("searchQuery");
            Student student = studentDAO.getStudentsByCode(studentCode);
            if (student != null) {
                request.setAttribute("student", student);
                request.getRequestDispatcher("ViewStudent.jsp").forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Student not found");
                request.getRequestDispatcher("ManageStudents.jsp").forward(request, response);
            }
        }
        else  if ("studentsWithNoCoursesOrZeroGrades".equals(action)) {
        // Lấy danh sách sinh viên thỏa mãn điều kiện
        List<Student> students = studentDAO.getStudentsWithNoCoursesOrZeroGrades();

        // Gửi danh sách đến JSP
        request.setAttribute("students", students);
        request.getRequestDispatcher("ListStudentKoDuDieuKien.jsp").forward(request, response);
    }
        

    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");

        if ("add".equals(action)) {
    try {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String gender = request.getParameter("gender");
        String dob = request.getParameter("dob");
        String studentCode = request.getParameter("studentCode");
        String major = request.getParameter("major");
        String department = request.getParameter("department");
        int year = Integer.parseInt(request.getParameter("year"));

        Student student = new Student(
            new User(0, username, password, "student", fullName, email, phone, address, gender, dob),
            studentCode, major, department, year
        );

        // Kiểm tra nếu việc thêm sinh viên thành công
        if (studentDAO.addStudent(student)) {
            request.setAttribute("successMessage", "Thêm sinh viên thành công!");
        } else {
            request.setAttribute("errorMessage", "Thêm sinh viên thất bại!");
        }

        request.getRequestDispatcher("ManageStudents.jsp").forward(request, response);
    } catch (Exception e) {
        e.printStackTrace();
        request.setAttribute("errorMessage", "Error adding student.");
        request.getRequestDispatcher("ManageStudents.jsp").forward(request, response);
    }

    
        }else if ("deleteMultiple".equals(action)) {
    String[] studentIds = request.getParameterValues("studentIds");
    if (studentIds != null && studentIds.length > 0) {
        boolean allDeleted = true;
        for (String id : studentIds) {
            int studentId = Integer.parseInt(id);
            if (!studentDAO.deleteStudent(studentId)) {
                allDeleted = false;
            }
        }
        if (allDeleted) {
            request.setAttribute("successMessage", "Xóa các sinh viên đã chọn thành công!");
        } else {
            request.setAttribute("errorMessage", "Một số sinh viên không thể xóa được!");
        }
    } else {
        request.setAttribute("errorMessage", "Vui lòng chọn ít nhất một sinh viên để xóa.");
    }
    request.getRequestDispatcher("ListStudentKoDuDieuKien.jsp").forward(request, response);
}
        else if ("update".equals(action)) {
            try {
                int studentId = Integer.parseInt(request.getParameter("id"));
                String username = request.getParameter("username");
                String fullName = request.getParameter("fullName");
                String email = request.getParameter("email");
                String phone = request.getParameter("phone");
                String address = request.getParameter("address");
                String gender = request.getParameter("gender");
                String dob = request.getParameter("dob");
                String studentCode = request.getParameter("studentCode");
                String major = request.getParameter("major");
                String department = request.getParameter("department");
                int year = Integer.parseInt(request.getParameter("year"));

                Student student = new Student(
                    new User(studentId, username, null, "student", fullName, email, phone, address, gender, dob),
                    studentCode, major, department, year
                );

                studentDAO.updateStudent(student);


                response.sendRedirect("StudentController?action=list");
            } catch (Exception e) {
                e.printStackTrace();
                response.getWriter().println("Error updating student.");
            }
        }
    }
}
