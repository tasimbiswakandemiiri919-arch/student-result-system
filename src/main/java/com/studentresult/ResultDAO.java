package com.studentresult;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Result operations.
 */
public class ResultDAO {

    // Add a result
    public boolean addResult(String studentNumber, String subjectCode,
                             double coursework, double exam, String semester, String academicYear) {
        // Calculate overall and grade
        double overall = Result.calculateOverall(coursework, exam);
        String grade   = Result.calculateGrade(overall);

        String sql = """
            INSERT INTO results (student_id, subject_id, coursework_mark, exam_mark,
                overall_mark, grade, semester, academic_year)
            SELECT s.student_id, sub.subject_id, ?, ?, ?, ?, ?, ?
            FROM students s, subjects sub
            WHERE s.student_number = ? AND sub.subject_code = ?
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, coursework);
            ps.setDouble(2, exam);
            ps.setDouble(3, overall);
            ps.setString(4, grade);
            ps.setString(5, semester);
            ps.setString(6, academicYear);
            ps.setString(7, studentNumber);
            ps.setString(8, subjectCode);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Error adding result: " + e.getMessage());
            return false;
        }
    }

    // Get all results for a student
    public List<Result> getResultsByStudent(String studentNumber) {
        List<Result> results = new ArrayList<>();
        String sql = """
            SELECT r.result_id, s.student_number, sub.subject_code, sub.subject_name,
                   r.coursework_mark, r.exam_mark, r.overall_mark, r.grade,
                   r.semester, r.academic_year
            FROM results r
            JOIN students s   ON r.student_id  = s.student_id
            JOIN subjects sub ON r.subject_id  = sub.subject_id
            WHERE s.student_number = ?
            ORDER BY r.semester, sub.subject_code
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentNumber);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                results.add(new Result(
                    rs.getInt("result_id"),
                    rs.getString("student_number"),
                    rs.getString("subject_code"),
                    rs.getString("subject_name"),
                    rs.getDouble("coursework_mark"),
                    rs.getDouble("exam_mark"),
                    rs.getDouble("overall_mark"),
                    rs.getString("grade"),
                    rs.getString("semester"),
                    rs.getString("academic_year")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching results: " + e.getMessage());
        }
        return results;
    }

    // Calculate GPA for a student
    public double calculateGPA(String studentNumber) {
        List<Result> results = getResultsByStudent(studentNumber);
        if (results.isEmpty()) return 0.0;
        double total = 0;
        for (Result r : results) {
            String g = r.getGrade();
            double points = switch (g) {
                case "D" -> 4.0;
                case "C" -> 3.0;
                case "P" -> 2.0;
                default  -> 0.0;
            };
            total += points;
        }
        return total / results.size();
    }

    // Get all subjects
    public List<String[]> getAllSubjects() {
        List<String[]> subjects = new ArrayList<>();
        String sql = "SELECT subject_code, subject_name FROM subjects ORDER BY subject_code";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                subjects.add(new String[]{rs.getString("subject_code"), rs.getString("subject_name")});
            }
        } catch (SQLException e) {
            System.out.println("Error fetching subjects: " + e.getMessage());
        }
        return subjects;
    }

    // Get top performing students
    public void printTopStudents() {
        String sql = """
            SELECT s.student_number, s.first_name, s.last_name,
                   AVG(r.overall_mark) as avg_mark
            FROM results r
            JOIN students s ON r.student_id = s.student_id
            GROUP BY s.student_id
            ORDER BY avg_mark DESC
            LIMIT 5
            """;
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\n  Rank | Student Number | Name                      | Average");
            System.out.println("  -----|----------------|---------------------------|--------");
            int rank = 1;
            while (rs.next()) {
                System.out.printf("  %-4d | %-14s | %-25s | %.1f%%%n",
                    rank++,
                    rs.getString("student_number"),
                    rs.getString("first_name") + " " + rs.getString("last_name"),
                    rs.getDouble("avg_mark"));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching top students: " + e.getMessage());
        }
    }
}
