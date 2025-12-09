CREATE DATABASE IF NOT EXISTS studentmanagement;
USE studentmanagement;

-- Bảng `user`
CREATE TABLE `user` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(50) NOT NULL UNIQUE,
  `password` VARCHAR(255) NOT NULL,
  `role` ENUM('admin','student','teacher') NOT NULL,
  `fullName` VARCHAR(100) NOT NULL,
  `email` VARCHAR(100) DEFAULT NULL,
  `phone` VARCHAR(20) DEFAULT NULL,
  `address` VARCHAR(255) DEFAULT NULL,
  `gender` ENUM('Male','Female') DEFAULT NULL,
  `dob` DATE DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Bảng `teacher`
CREATE TABLE `teacher` (
  `teacherId` INT NOT NULL,
  `teacherCode` VARCHAR(20) NOT NULL UNIQUE,
  `department` VARCHAR(100) DEFAULT NULL,
  `specialization` VARCHAR(100) DEFAULT NULL,
  PRIMARY KEY (`teacherId`),
  CONSTRAINT `teacher_fk` FOREIGN KEY (`teacherId`) REFERENCES `user` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Bảng `student`
CREATE TABLE `student` (
  `studentId` INT NOT NULL,
  `studentCode` VARCHAR(20) NOT NULL UNIQUE,
  `major` VARCHAR(100) DEFAULT NULL,
  `department` VARCHAR(100) DEFAULT NULL,
  `year` INT DEFAULT NULL,
  PRIMARY KEY (`studentId`),
  CONSTRAINT `student_fk` FOREIGN KEY (`studentId`) REFERENCES `user` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Bảng `admin`
CREATE TABLE `admin` (
  `adminId` INT NOT NULL,
  PRIMARY KEY (`adminId`),
  CONSTRAINT `admin_fk` FOREIGN KEY (`adminId`) REFERENCES `user` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Bảng `course`
CREATE TABLE `course` (
  `courseId` INT NOT NULL AUTO_INCREMENT,
  `courseName` VARCHAR(100) NOT NULL,
  `courseCode` VARCHAR(20) NOT NULL UNIQUE,
  `credits` INT DEFAULT NULL,
  `semester` INT DEFAULT NULL,
  PRIMARY KEY (`courseId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Bảng `enrollment`
CREATE TABLE `enrollment` (
  `enrollmentId` INT NOT NULL AUTO_INCREMENT,
  `studentId` INT DEFAULT NULL,
  `courseId` INT DEFAULT NULL,
  PRIMARY KEY (`enrollmentId`),
  KEY `studentId_fk` (`studentId`),
  KEY `courseId_fk` (`courseId`),
  CONSTRAINT `enrollment_student_fk` FOREIGN KEY (`studentId`) REFERENCES `student` (`studentId`) ON DELETE CASCADE,
  CONSTRAINT `enrollment_course_fk` FOREIGN KEY (`courseId`) REFERENCES `course` (`courseId`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Bảng `grades`
CREATE TABLE `grades` (
  `gradeId` INT NOT NULL AUTO_INCREMENT,
  `studentId` INT DEFAULT NULL,
  `courseId` INT DEFAULT NULL,
  `grade` FLOAT DEFAULT NULL,
  PRIMARY KEY (`gradeId`),
  UNIQUE KEY `unique_course_student` (`courseId`, `studentId`),
  KEY `studentId_fk` (`studentId`),
  CONSTRAINT `grades_student_fk` FOREIGN KEY (`studentId`) REFERENCES `student` (`studentId`) ON DELETE CASCADE,
  CONSTRAINT `grades_course_fk` FOREIGN KEY (`courseId`) REFERENCES `course` (`courseId`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Bảng `notifications`
CREATE TABLE `notifications` (
  `id` INT NOT NULL AUTO_INCREMENT,
  `title` VARCHAR(255) NOT NULL,
  `content` TEXT NOT NULL,
  `target_group` ENUM('ALL','STUDENT','TEACHER','ADMIN') DEFAULT 'ALL',
  `created_at` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  `created_by` INT DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `created_by_fk` (`created_by`),
  CONSTRAINT `notifications_user_fk` FOREIGN KEY (`created_by`) REFERENCES `user` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Bảng `teachercourse`
CREATE TABLE `teachercourse` (
  `teacherId` INT DEFAULT NULL,
  `courseId` INT DEFAULT NULL,
  KEY `teacherId_fk` (`teacherId`),
  KEY `courseId_fk` (`courseId`),
  CONSTRAINT `teachercourse_teacher_fk` FOREIGN KEY (`teacherId`) REFERENCES `teacher` (`teacherId`) ON DELETE CASCADE,
  CONSTRAINT `teachercourse_course_fk` FOREIGN KEY (`courseId`) REFERENCES `course` (`courseId`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;


-- Thêm dữ liệu mẫu vào bảng User
INSERT INTO `user` (username, password, role, fullName, email, phone, address, gender, dob) VALUES
('admin1', 'password123', 'admin', 'Admin User', 'admin@example.com', '1234567890', 'Hanoi, Vietnam', 'Male', '1990-01-01'),
('student1', 'password123', 'student', 'Nguyen Van A', 'student1@example.com', '0987654321', 'HCM City, Vietnam', 'Male', '2003-05-15'),
('student2', 'password123', 'student', 'Tran Thi B', 'student2@example.com', '0912345678', 'Da Nang, Vietnam', 'Female', '2002-11-20'),
('teacher1', 'password123', 'teacher', 'Le Van C', 'teacher1@example.com', '0123456789', 'Hue, Vietnam', 'Male', '1985-03-10');

-- Thêm dữ liệu mẫu vào bảng Admin
INSERT INTO `admin` (adminId) VALUES
(1);

-- Thêm dữ liệu mẫu vào bảng Student
INSERT INTO `student` (studentId, studentCode, major, department, year) VALUES
(2, 'S001', 'Computer Science', 'IT', 3),
(3, 'S002', 'Business Management', 'Business', 2);

-- Thêm dữ liệu mẫu vào bảng Teacher
INSERT INTO `teacher` (teacherId, teacherCode, department, specialization) VALUES
(4, 'T001', 'IT', 'Programming');

-- Thêm dữ liệu mẫu vào bảng Course
INSERT INTO `course` (courseName, courseCode, credits, semester) VALUES
('Toán', 'C001', 3, 1),
('Tin', 'C002', 4, 1),
('Khoa học', 'C003', 3, 2),
('Xã hội', 'C004', 2, 2);

-- Thêm dữ liệu mẫu vào bảng TeacherCourse
INSERT INTO `teachercourse` (teacherId, courseId) VALUES
(4, 1),
(4, 2),
(4, 3);

-- Thêm dữ liệu mẫu vào bảng Enrollment
INSERT INTO `enrollment` (studentId, courseId) VALUES
(2, 1), 
(2, 2),
(3, 4); 

-- Thêm dữ liệu mẫu vào bảng Grades
INSERT INTO `grades` (studentId, courseId, grade) VALUES
(2, 1, 0),
(2, 2, 0), 
(3, 4, 8.5); 

-- Thêm dữ liệu mẫu vào bảng Notifications
INSERT INTO `notifications` (title, content, target_group, created_by) VALUES
('Thông báo nghỉ lễ', 'Đây là thông báo nghỉ lễ dành cho sinh viên và giảng viên', 'ALL', 1),
('Thông báo đóng học phí', 'Thông báo đóng học phí đến tất cả sinh viên năm nhất.', 'STUDENT', 1);
