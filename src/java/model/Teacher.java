package model;

public class Teacher extends User {
    private String teacherCode;
    private String department;
    private String specialization;

    public Teacher(int id, String username, String password, String fullName, String email, String phone,
                   String address, String gender, String dob, String teacherCode, String department, String specialization) {
        super(id, username, password, "teacher", fullName, email, phone, address, gender, dob);
        this.teacherCode = teacherCode;
        this.department = department;
        this.specialization = specialization;
    }

    // Getters và Setters
    public String getTeacherCode() {
        return teacherCode;
    }

    public void setTeacherCode(String teacherCode) {
        this.teacherCode = teacherCode;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
