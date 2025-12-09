package dao;

import model.User;
import utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Student;
import model.Teacher;

public class UserDAO {
    public User login(String username, String password) {
        String query = "SELECT * FROM User WHERE username = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getString("fullName"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("gender"),
                        rs.getString("dob")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean validateUser(String username, String password) {
        String query = "SELECT * FROM User WHERE username = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean updatePassword(int userId, String newPassword) {
        String query = "UPDATE User SET password = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, newPassword);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

public User getUserByUsernameAndPassword(String username, String password) {
    String query = "SELECT * FROM User WHERE username = ? AND password = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setString(1, username);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new User(
                rs.getInt("id"),
                rs.getString("username"),
                null, // Không trả về mật khẩu
                rs.getString("role"),
                rs.getString("fullName"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("address"),
                rs.getString("gender"),
                rs.getString("dob")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null; // Không tìm thấy người dùng
}
public User getUserById(int userId) {
    String query = "SELECT * FROM User WHERE id = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new User(
                rs.getInt("id"),
                rs.getString("username"),
                null, // Không trả về mật khẩu
                rs.getString("role"),
                rs.getString("fullName"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("address"),
                rs.getString("gender"),
                rs.getString("dob")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null; // Không tìm thấy người dùng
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
            User user = new User(
                rs.getInt("id"),
                rs.getString("username"),
                null, // Không trả về mật khẩu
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
public Teacher getTeacherById(int teacherId) {
    String query = "SELECT t.teacherId, t.teacherCode, t.department, t.specialization, " +
                   "u.id, u.username, u.fullName, u.email, u.phone, u.address, u.gender, u.dob " +
                   "FROM Teacher t " +
                   "JOIN User u ON t.teacherId = u.id WHERE t.teacherId = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setInt(1, teacherId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Teacher(
                rs.getInt("id"),
                rs.getString("username"),
                null, // Không trả về mật khẩu
                rs.getString("fullName"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("address"),
                rs.getString("gender"),
                rs.getString("dob"),
                rs.getString("teacherCode"),
                rs.getString("department"),
                rs.getString("specialization") // Lấy specialization
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}


}
