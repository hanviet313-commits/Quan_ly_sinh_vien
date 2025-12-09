package model;

public class Schedule {
    private int scheduleId;
    private int courseId;
    private int teacherId;
    private String classTime;
    private String room;

    public Schedule(int scheduleId, int courseId, int teacherId, String classTime, String room) {
        this.scheduleId = scheduleId;
        this.courseId = courseId;
        this.teacherId = teacherId;
        this.classTime = classTime;
        this.room = room;
    }

    public int getScheduleId() { return scheduleId; }
    public void setScheduleId(int scheduleId) { this.scheduleId = scheduleId; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public int getTeacherId() { return teacherId; }
    public void setTeacherId(int teacherId) { this.teacherId = teacherId; }

    public String getClassTime() { return classTime; }
    public void setClassTime(String classTime) { this.classTime = classTime; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }
}
