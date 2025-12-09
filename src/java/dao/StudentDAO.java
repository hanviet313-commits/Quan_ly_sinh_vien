package dao;

import model.Student;
import model.User;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // Lấy danh sách tất cả sinh viên
   public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String query = "SELECT s.studentId, s.studentCode, s.major, s.department, s.year, " +
                     "u.id, u.username, u.fullName, u.email, u.phone, u.address, u.gender, u.dob " +
                       "FROM Student s " +
                       "JOIN User u ON s.studentId = u.id " +
                       "ORDER BY s.studentCode ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                User user = new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    null, // Không lấy mật khẩu
                    "student",
                    rs.getString("fullName"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("address"),
                    rs.getString("gender"),
                    rs.getString("dob")
                );

                Student student = new Student(
                    user,
                    rs.getString("studentCode"),
                    rs.getString("major"),
                    rs.getString("department"),
                    rs.getInt("year")
                );

                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }




    // Thêm sinh viên mới
    public boolean addStudent(Student student) {
        String queryUser = "INSERT INTO User (username, password, role, fullName, email, phone, address, gender, dob) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String queryStudent = "INSERT INTO Student (studentId, studentCode, major, department, year) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psUser = conn.prepareStatement(queryUser, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement psStudent = conn.prepareStatement(queryStudent)) {

            // Thêm vào bảng User
            psUser.setString(1, student.getUsername());
            psUser.setString(2, student.getPassword());
            psUser.setString(3, "student");
            psUser.setString(4, student.getFullName());
            psUser.setString(5, student.getEmail());
            psUser.setString(6, student.getPhone());
            psUser.setString(7, student.getAddress());
            psUser.setString(8, student.getGender());
            psUser.setString(9, student.getDob());
            psUser.executeUpdate();

            ResultSet rs = psUser.getGeneratedKeys();
            if (rs.next()) {
                int userId = rs.getInt(1);

                // Thêm vào bảng Student
                psStudent.setInt(1, userId);
                psStudent.setString(2, student.getStudentCode());
                psStudent.setString(3, student.getMajor());
                psStudent.setString(4, student.getDepartment());
                psStudent.setInt(5, student.getYear());
                psStudent.executeUpdate();
                
                return true; // Thành công
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
       return false;
    }

    // Sửa thông tin sinh viên
    public void updateStudent(Student student) {
    String queryUser = "UPDATE User SET fullName = ?, email = ?, phone = ?, address = ?, gender = ?, dob = ? WHERE id = ?";
    String queryStudent = "UPDATE Student SET studentCode = ?, major = ?, department = ?, year = ? WHERE studentId = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement psUser = conn.prepareStatement(queryUser);
         PreparedStatement psStudent = conn.prepareStatement(queryStudent)) {

        // Cập nhật thông tin bảng User
        psUser.setString(1, student.getFullName());
        psUser.setString(2, student.getEmail());
        psUser.setString(3, student.getPhone());
        psUser.setString(4, student.getAddress());
        psUser.setString(5, student.getGender());
        psUser.setString(6, student.getDob());
        psUser.setInt(7, student.getId());
        psUser.executeUpdate();

        // Cập nhật thông tin bảng Student
        psStudent.setString(1, student.getStudentCode());
        psStudent.setString(2, student.getMajor());
        psStudent.setString(3, student.getDepartment());
        psStudent.setInt(4, student.getYear());
        psStudent.setInt(5, student.getId());
        psStudent.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}


public boolean deleteStudent(int studentId) {
    String sql = "DELETE FROM User " +
                 "WHERE id = ? " +
                 "AND ( " +
                 "    NOT EXISTS ( " +
                 "        SELECT 1 FROM Enrollment WHERE studentId = ? " +
                 "    ) " +
                 "    OR NOT EXISTS ( " +
                 "        SELECT 1 FROM Grades WHERE studentId = ? AND grade <> 0 " +
                 "    ) " +
                 ")";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        // Gán giá trị tham số
        ps.setInt(1, studentId);
        ps.setInt(2, studentId);
        ps.setInt(3, studentId);

        // Thực thi câu lệnh
        int rowsAffected = ps.executeUpdate();
        return rowsAffected > 0; // Nếu có ít nhất 1 bản ghi bị xóa thì trả về true
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false; // Trả về false nếu không xóa được
}


    public Student getStudentById(int studentId) {
        String query = "SELECT s.studentId, s.studentCode, s.major, s.department, s.year, " +
                       "u.id, u.username, u.fullName, u.email, u.phone, u.address, u.gender, u.dob " +
                       "FROM Student s " +
                       "JOIN User u ON s.studentId = u.id WHERE s.studentId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Tạo đối tượng User
                User user = new User(
                    rs.getInt("id"),
                    rs.getString("username"),
                    null, // Không cần lấy mật khẩu
                    "student",
                    rs.getString("fullName"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("address"),
                    rs.getString("gender"),
                    rs.getString("dob")
                );

                // Tạo đối tượng Student từ User và các thông tin bổ sung
                return new Student(
                    user,
                    rs.getString("studentCode"),
                    rs.getString("major"),
                    rs.getString("department"),
                    rs.getInt("year")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

public Student getStudentsByCode(String studentCode) {
    String query = "SELECT s.studentId, s.studentCode, s.major, s.department, s.year, " +
                   "u.id, u.username, u.fullName, u.email, u.phone, u.address, u.gender, u.dob " +
                   "FROM Student s " +
                   "JOIN User u ON s.studentId = u.id WHERE s.studentCode = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, studentCode);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            User user = new User(
                rs.getInt("id"),
                rs.getString("username"),
                null, 
                "student",
                rs.getString("fullName"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("address"),
                rs.getString("gender"),
                rs.getString("dob")
            );

            return new Student(
                user,
                rs.getString("studentCode"),
                rs.getString("major"),
                rs.getString("department"),
                rs.getInt("year")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}

public List<Student> getStudentsWithNoCoursesOrZeroGrades() {
    List<Student> students = new ArrayList<>();
    String query = "SELECT u.id, s.studentCode, u.username, u.fullName, u.email, u.phone, u.address, u.gender, u.dob " +
                   "FROM user u " +
                   "JOIN student s ON u.id = s.studentId " +
                   "WHERE NOT EXISTS ( " +
                   "    SELECT 1 FROM enrollment e WHERE e.studentId = s.studentId " +
                   ") " +
                   "OR NOT EXISTS ( " +
                   "    SELECT 1 FROM grades g WHERE g.studentId = s.studentId AND g.grade > 0 " +
                   ")";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            // Tạo đối tượng User
            User user = new User(
                rs.getInt("id"),
                rs.getString("username"),
                null, // Không cần mật khẩu
                "student",
                rs.getString("fullName"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("address"),
                rs.getString("gender"),
                rs.getString("dob")
            );

            // Tạo đối tượng Student với studentCode
            Student student = new Student(
                user,
                rs.getString("studentCode"), // Lấy studentCode
                null, // Không cần major
                null, // Không cần department
                0    // Không cần year
            );

            // Thêm vào danh sách
            students.add(student);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return students;
}


    
}
