package model;

public class Grades {
    private int gradeId;
    private int studentId;
    private int courseId;
    private float grade;
    private String courseName;

    // Constructor có tham số
    public Grades(int gradeId, int studentId, int courseId, float grade, String courseName) {
        this.gradeId = gradeId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.grade = grade;
        this.courseName = courseName;
    }

    // Constructor không tham số (dùng khi cần khởi tạo rỗng)
    public Grades() {
    }

    // Các getter và setter
    public int getGradeId() {
        return gradeId;
    }

    public void setGradeId(int gradeId) {
        this.gradeId = gradeId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public float getGrade() {
        return grade;
    }

    public void setGrade(float grade) {
        this.grade = grade;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
}
