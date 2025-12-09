package dao;

import utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Grades;
import model.User;

public class EnrollmentDAO {
    public boolean isCourseRegistered(int studentId, int courseId) {
        String sql = "SELECT COUNT(*) FROM Enrollment WHERE studentId = ? AND courseId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, studentId);
            stmt.setInt(2, courseId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void registerCourse(int studentId, int courseId) {
        String sqlEnrollment = "INSERT INTO Enrollment (studentId, courseId) VALUES (?, ?)";
        String sqlGrades = "INSERT INTO Grades (studentId, courseId, grade) VALUES (?, ?, NULL)";
        try (Connection conn = DBConnection.getConnection()) {
        // Đăng ký khóa học vào bảng Enrollment
        try (PreparedStatement stmtEnrollment = conn.prepareStatement(sqlEnrollment)) {
            stmtEnrollment.setInt(1, studentId);
            stmtEnrollment.setInt(2, courseId);
            stmtEnrollment.executeUpdate();
        }

        // Thêm dòng vào bảng Grades với điểm trống
        try (PreparedStatement stmtGrades = conn.prepareStatement(sqlGrades)) {
            stmtGrades.setInt(1, studentId);
            stmtGrades.setInt(2, courseId);
            stmtGrades.executeUpdate();
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    }
    public void unregisterCourse(int studentId, int courseId) {
    String sqlEnrollment = "DELETE FROM Enrollment WHERE studentId = ? AND courseId = ?";
    String sqlGrades = "DELETE FROM Grades WHERE studentId = ? AND courseId = ?";
    
    try (Connection conn = DBConnection.getConnection()) {
        // Bắt đầu transaction
        conn.setAutoCommit(false);

        // Xóa bản ghi trong bảng Enrollment
        try (PreparedStatement stmtEnrollment = conn.prepareStatement(sqlEnrollment)) {
            stmtEnrollment.setInt(1, studentId);
            stmtEnrollment.setInt(2, courseId);
            stmtEnrollment.executeUpdate();
        }

        // Xóa bản ghi trong bảng Grades
        try (PreparedStatement stmtGrades = conn.prepareStatement(sqlGrades)) {
            stmtGrades.setInt(1, studentId);
            stmtGrades.setInt(2, courseId);
            stmtGrades.executeUpdate();
        }

        // Commit transaction
        conn.commit();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

 // Lấy danh sách sinh viên đã đăng ký khóa học cụ thể
    public List<User> getStudentsByCourse(int courseId) {
        List<User> students = new ArrayList<>();
        String query = "SELECT u.id, u.username, u.fullName, u.email, u.phone, u.address, u.gender, u.dob " +
                       "FROM Enrollment e " +
                       "JOIN User u ON e.studentId = u.id " +
                       "WHERE e.courseId = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, courseId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                User student = new User(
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
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

public void updateGrade(int studentId, int courseId, float grade) {
    String query = "INSERT INTO grades (studentId, courseId, grade) " +
                   "VALUES (?, ?, ?) " +
                   "ON DUPLICATE KEY UPDATE grade = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setInt(1, studentId);
        ps.setInt(2, courseId);
        ps.setFloat(3, grade);
        ps.setFloat(4, grade); // Cập nhật nếu tồn tại
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    public List<Grades> getGradesByCourse(int courseId) {
    List<Grades> gradesList = new ArrayList<>();
    String query = "SELECT g.gradeId, g.studentId, g.courseId, g.grade, c.courseName " +
                   "FROM grades g " +
                   "JOIN course c ON g.courseId = c.courseId " +
                   "WHERE g.courseId = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setInt(1, courseId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Grades grade = new Grades(
                    rs.getInt("gradeId"),
                    rs.getInt("studentId"),
                    rs.getInt("courseId"),
                    rs.getFloat("grade"),
                    rs.getString("courseName") 
            );
            gradesList.add(grade);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return gradesList;
}

public List<Grades> getGradesByStudent(int studentId) {
    List<Grades> studentGradesList  = new ArrayList<>();
    String query = "SELECT g.gradeId, g.studentId, g.courseId, g.grade, c.courseName " +
                   "FROM grades g " +
                   "JOIN course c ON g.courseId = c.courseId " +
                   "WHERE g.studentId = ?";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setInt(1, studentId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Grades grade = new Grades(
                    rs.getInt("gradeId"),
                    rs.getInt("studentId"),
                    rs.getInt("courseId"),
                    rs.getFloat("grade"),
                    rs.getString("courseName")
            );
            studentGradesList .add(grade);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return studentGradesList ;
}

}
