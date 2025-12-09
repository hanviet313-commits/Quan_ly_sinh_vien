package model;

public class Student extends User {
    private String studentCode;
    private String major;
    private String department;
    private int year;

    // Constructor đầy đủ
    public Student(int id, String username, String password, String role, String fullName, String email,
                   String phone, String address, String gender, String dob,
                   String studentCode, String major, String department, int year) {
        super(id, username, password, role, fullName, email, phone, address, gender, dob);
        this.studentCode = studentCode;
        this.major = major;
        this.department = department;
        this.year = year;
    }

    // Constructor sử dụng đối tượng User và các thông tin bổ sung
    public Student(User user, String studentCode, String major, String department, int year) {
        super(user.getId(), user.getUsername(), user.getPassword(), user.getRole(), user.getFullName(),
              user.getEmail(), user.getPhone(), user.getAddress(), user.getGender(), user.getDob());
        this.studentCode = studentCode;
        this.major = major;
        this.department = department;
        this.year = year;
    }

    // Getters và Setters
    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
