package dao;

import model.Course;
import utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    // Lấy danh sách tất cả các khóa học
     public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String query = "SELECT * FROM Course";
        
         try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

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


    // Thêm khóa học mới
    public void addCourse(Course course) {
        String query = "INSERT INTO Course (courseName, courseCode, credits, semester) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, course.getCourseName());
            ps.setString(2, course.getCourseCode()); // Sử dụng CourseCode
            ps.setInt(3, course.getCredits());
            ps.setInt(4, course.getSemester());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Cập nhật khóa học
    public void updateCourse(Course course) {
        String query = "UPDATE Course SET courseName = ?, courseCode = ?, credits = ?, semester = ? WHERE courseId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, course.getCourseName());
            ps.setString(2, course.getCourseCode()); 
            ps.setInt(3, course.getCredits());
            ps.setInt(4, course.getSemester());
            ps.setInt(5, course.getCourseId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Xóa khóa học
    public void deleteCourse(int courseId) {
        String query = "DELETE FROM Course WHERE courseId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, courseId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Lấy khóa học theo ID
    public Course getCourseById(int courseId) {
        String query = "SELECT * FROM Course WHERE courseId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, courseId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Course(
                        rs.getInt("courseId"),
                        rs.getString("courseName"),
                        rs.getString("courseCode"), // Sử dụng CourseCode
                        rs.getInt("credits"),
                        rs.getInt("semester")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Lấy khóa học theo CourseCode
    public Course getCourseByCode(String courseCode) {
        String query = "SELECT * FROM Course WHERE courseCode = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, courseCode);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Course(
                        rs.getInt("courseId"),
                        rs.getString("courseName"),
                        rs.getString("courseCode"),
                        rs.getInt("credits"),
                        rs.getInt("semester")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
