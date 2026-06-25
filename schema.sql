CREATE DATABASE IF NOT EXISTS student_result_system;
USE student_result_system;

CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    student_number VARCHAR(20) UNIQUE NOT NULL,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    programme VARCHAR(100) NOT NULL,
    year_of_study INT NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS subjects (
    subject_id INT AUTO_INCREMENT PRIMARY KEY,
    subject_code VARCHAR(20) UNIQUE NOT NULL,
    subject_name VARCHAR(100) NOT NULL,
    credit_hours INT NOT NULL DEFAULT 3
);

CREATE TABLE IF NOT EXISTS results (
    result_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    subject_id INT NOT NULL,
    coursework_mark DECIMAL(5,2) NOT NULL,
    exam_mark DECIMAL(5,2) NOT NULL,
    overall_mark DECIMAL(5,2) NOT NULL,
    grade VARCHAR(2) NOT NULL,
    semester VARCHAR(20) NOT NULL,
    academic_year VARCHAR(10) NOT NULL,
    CONSTRAINT fk_result_student FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_result_subject FOREIGN KEY (subject_id) REFERENCES subjects(subject_id) ON DELETE CASCADE
);

-- Seed data
INSERT INTO subjects (subject_code, subject_name, credit_hours) VALUES
('SE2201', 'Data Structures & Algorithms', 4),
('SE2202', 'Software Quality Management', 3),
('SE2203', 'Emerging Technologies', 3),
('SE2204', 'Cybersecurity', 3),
('SE2205', 'Programming III', 4),
('SE2206', 'Enterprise Application Development II', 4),
('SE2207', 'Engineering Mathematics', 3),
('SE2208', 'Research Methods', 2);

INSERT INTO students (student_number, first_name, last_name, email, programme, year_of_study) VALUES
('T2480193', 'Tasimbiswa', 'Kandemiiri', 'tasimbiswakandemiiri919@gmail.com', 'Diploma in Software Engineering', 2),
('T2480194', 'Farai', 'Moyo', 'farai.moyo@student.tcfl.ac.zw', 'Diploma in Software Engineering', 2),
('T2480195', 'Rudo', 'Chikwanda', 'rudo.chikwanda@student.tcfl.ac.zw', 'Diploma in Software Engineering', 2);

INSERT INTO results (student_id, subject_id, coursework_mark, exam_mark, overall_mark, grade, semester, academic_year) VALUES
(1, 1, 85, 72, 77, 'C', 'SEM4', '2025/2026'),
(1, 2, 78, 65, 70, 'C', 'SEM4', '2025/2026'),
(1, 3, 90, 68, 76, 'C', 'SEM4', '2025/2026'),
(1, 4, 82, 70, 74, 'C', 'SEM4', '2025/2026'),
(1, 5, 88, 75, 80, 'D', 'SEM4', '2025/2026'),
(2, 1, 70, 60, 64, 'P', 'SEM4', '2025/2026'),
(2, 2, 65, 55, 59, 'P', 'SEM4', '2025/2026'),
(3, 1, 92, 85, 88, 'D', 'SEM4', '2025/2026'),
(3, 5, 95, 88, 91, 'D', 'SEM4', '2025/2026');
