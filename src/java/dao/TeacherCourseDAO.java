package dao;

import utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Course;

public class TeacherCourseDAO {

    // Kiểm tra xem giảng viên đã đăng ký dạy môn học chưa
    public boolean isCourseAssigned(int teacherId, int courseId) {
        String query = "SELECT COUNT(*) FROM TeacherCourse WHERE teacherId = ? AND courseId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, teacherId);
            ps.setInt(2, courseId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Đăng ký môn học cho giảng viên
    public void assignCourse(int teacherId, int courseId) {
        String query = "INSERT INTO TeacherCourse (teacherId, courseId) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, teacherId);
            ps.setInt(2, courseId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Hủy đăng ký môn học của giảng viên
    public void unregisterTeachingCourse(int teacherId, int courseId) {
        String sql = "DELETE FROM TeacherCourse WHERE teacherId = ? AND courseId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, teacherId);
            stmt.setInt(2, courseId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Phương thức lấy danh sách các khóa học mà giảng viên đã đăng ký dạy
    public List<Course> getCoursesByTeacher(int teacherId) {
        List<Course> courses = new ArrayList<>();
        String query = "SELECT c.courseId, c.courseName, c.courseCode, c.credits, c.semester " +
                       "FROM Course c " +
                       "JOIN TeacherCourse tc ON c.courseId = tc.courseId " +
                       "WHERE tc.teacherId = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, teacherId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Course course = new Course(
                        rs.getInt("courseId"),
                        rs.getString("courseName"),
                        rs.getString("courseCode"),
                        rs.getInt("credits"),
                        rs.getInt("semester")
                );
                courses.add(course);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }
    // Kiểm tra xem khóa học đã được giảng viên nào đăng ký chưa
public boolean isCourseAlreadyAssigned(int courseId) {
    String query = "SELECT COUNT(*) FROM TeacherCourse WHERE courseId = ?";
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setInt(1, courseId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0; // Trả về true nếu có bản ghi
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}

}