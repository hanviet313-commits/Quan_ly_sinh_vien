package dao;

import model.Teacher;
import model.User;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAO {

    // Retrieve all teachers
    public List<Teacher> getAllTeachers() {
        List<Teacher> teachers = new ArrayList<>();
        String query = "SELECT t.teacherId, t.teacherCode, t.department, t.specialization, " +
                       "u.id, u.username, u.fullName, u.email, u.phone, u.address, u.gender, u.dob " +
                       "FROM Teacher t " +
                       "JOIN User u ON t.teacherId = u.id " +
                       "ORDER BY t.TeacherCode ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Teacher teacher = new Teacher(
                    rs.getInt("id"),
                    rs.getString("username"),
                    null, // Do not fetch the password
                    rs.getString("fullName"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("address"),
                    rs.getString("gender"),
                    rs.getString("dob"),
                    rs.getString("teacherCode"),
                    rs.getString("department"),
                    rs.getString("specialization") // Fetch specialization
                );
                teachers.add(teacher);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return teachers;
    }

    // Add a new teacher
    public void addTeacher(Teacher teacher) {
        String queryUser = "INSERT INTO User (username, password, role, fullName, email, phone, address, gender, dob) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String queryTeacher = "INSERT INTO Teacher (teacherId, teacherCode, department, specialization) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement psUser = null;
        PreparedStatement psTeacher = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction

            // Insert into User table
            psUser = conn.prepareStatement(queryUser, Statement.RETURN_GENERATED_KEYS);
            psUser.setString(1, teacher.getUsername());
            psUser.setString(2, teacher.getPassword());
            psUser.setString(3, "teacher");
            psUser.setString(4, teacher.getFullName());
            psUser.setString(5, teacher.getEmail());
            psUser.setString(6, teacher.getPhone());
            psUser.setString(7, teacher.getAddress());
            psUser.setString(8, teacher.getGender());
            psUser.setString(9, teacher.getDob());
            psUser.executeUpdate();

            // Retrieve generated userId
            rs = psUser.getGeneratedKeys();
            int userId = -1;
            if (rs.next()) {
                userId = rs.getInt(1);
            }

            if (userId > 0) {
                // Insert into Teacher table
                psTeacher = conn.prepareStatement(queryTeacher);
                psTeacher.setInt(1, userId);
                psTeacher.setString(2, teacher.getTeacherCode());
                psTeacher.setString(3, teacher.getDepartment());
                psTeacher.setString(4, teacher.getSpecialization()); // Insert specialization
                psTeacher.executeUpdate();
            }

            conn.commit(); // Commit transaction
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback(); // Rollback in case of error
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            try {
                if (rs != null) rs.close();
                if (psUser != null) psUser.close();
                if (psTeacher != null) psTeacher.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // Update teacher information
    public void updateTeacher(Teacher teacher) {
        String queryUser = "UPDATE User SET fullName = ?, email = ?, phone = ?, address = ?, gender = ?, dob = ? WHERE id = ?";
        String queryTeacher = "UPDATE Teacher SET teacherCode = ?, department = ?, specialization = ? WHERE teacherId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psUser = conn.prepareStatement(queryUser);
             PreparedStatement psTeacher = conn.prepareStatement(queryTeacher)) {

            // Update User table
            psUser.setString(1, teacher.getFullName());
            psUser.setString(2, teacher.getEmail());
            psUser.setString(3, teacher.getPhone());
            psUser.setString(4, teacher.getAddress());
            psUser.setString(5, teacher.getGender());
            psUser.setString(6, teacher.getDob());
            psUser.setInt(7, teacher.getId());
            psUser.executeUpdate();

            // Update Teacher table
            psTeacher.setString(1, teacher.getTeacherCode());
            psTeacher.setString(2, teacher.getDepartment());
            psTeacher.setString(3, teacher.getSpecialization()); // Update specialization
            psTeacher.setInt(4, teacher.getId());
            psTeacher.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete teacher
public boolean deleteTeacher(int teacherId) {
    String sql = "DELETE FROM User " +
                 "WHERE id = ? " +
                 "AND NOT EXISTS ( " +
                 "    SELECT 1 FROM TeacherCourse WHERE teacherId = ? " +
                 ")";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        // Gán giá trị tham số
        ps.setInt(1, teacherId);
        ps.setInt(2, teacherId);

        // Thực thi câu lệnh
        int rowsAffected = ps.executeUpdate();
        return rowsAffected > 0; // Nếu có ít nhất 1 bản ghi bị xóa thì trả về true
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false; // Trả về false nếu không xóa được
}


    // Retrieve teacher by ID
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
                    null, // Do not fetch password
                    rs.getString("fullName"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("address"),
                    rs.getString("gender"),
                    rs.getString("dob"),
                    rs.getString("teacherCode"),
                    rs.getString("department"),
                    rs.getString("specialization") // Fetch specialization
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }




    public Teacher getTeacherByCode(String teacherCode) {
    String query = "SELECT t.teacherId, t.teacherCode, t.department,t.specialization, " +
                   "u.id, u.username, u.fullName, u.email, u.phone, u.address, u.gender, u.dob " +
                   "FROM Teacher t " +
                   "JOIN User u ON t.teacherId = u.id WHERE t.teacherCode = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {

        ps.setString(1, teacherCode);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            User user = new User(
                rs.getInt("id"),
                rs.getString("username"),
                null, // Không cần lấy mật khẩu
                "teacher",
                rs.getString("fullName"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("address"),
                rs.getString("gender"),
                rs.getString("dob")
            );

            return new Teacher(
                user.getId(),
                user.getUsername(),
                null,
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress(),
                user.getGender(),
                user.getDob(),
                rs.getString("teacherCode"),
                rs.getString("department"),
                rs.getString("specialization")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}



 
}
