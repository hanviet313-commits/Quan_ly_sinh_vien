package model;

import java.sql.Timestamp;


public class Enrollment {
    private int enrollmentId;
    private int studentId;
    private int courseId;
    private Timestamp registrationDate;
    private float grade;

    public Enrollment(int enrollmentId, int studentId, int courseId,Timestamp registrationDate, float grade) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.registrationDate = registrationDate;
        this.grade = grade;
    }

    public int getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(int enrollmentId) { this.enrollmentId = enrollmentId; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public float getGrade() { return grade; }
    public void setGrade(float grade) { this.grade = grade; }
    public Timestamp getRegistrationDate() {
        return registrationDate;
    }
    public void setRegistrationDate(Timestamp registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void setStudentName(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
