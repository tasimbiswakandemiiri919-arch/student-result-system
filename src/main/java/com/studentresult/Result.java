package com.studentresult;

/**
 * Represents a student's result for a subject.
 */
public class Result {
    private int    resultId;
    private String studentNumber;
    private String subjectCode;
    private String subjectName;
    private double courseworkMark;
    private double examMark;
    private double overallMark;
    private String grade;
    private String semester;
    private String academicYear;

    public Result(int resultId, String studentNumber, String subjectCode,
                  String subjectName, double courseworkMark, double examMark,
                  double overallMark, String grade, String semester, String academicYear) {
        this.resultId      = resultId;
        this.studentNumber = studentNumber;
        this.subjectCode   = subjectCode;
        this.subjectName   = subjectName;
        this.courseworkMark = courseworkMark;
        this.examMark      = examMark;
        this.overallMark   = overallMark;
        this.grade         = grade;
        this.semester      = semester;
        this.academicYear  = academicYear;
    }

    // Getters
    public int    getResultId()      { return resultId; }
    public String getStudentNumber() { return studentNumber; }
    public String getSubjectCode()   { return subjectCode; }
    public String getSubjectName()   { return subjectName; }
    public double getCourseworkMark(){ return courseworkMark; }
    public double getExamMark()      { return examMark; }
    public double getOverallMark()   { return overallMark; }
    public String getGrade()         { return grade; }
    public String getSemester()      { return semester; }
    public String getAcademicYear()  { return academicYear; }

    /**
     * Calculates the grade based on overall mark.
     */
    public static String calculateGrade(double overall) {
        if (overall >= 80) return "D";
        if (overall >= 70) return "C";
        if (overall >= 50) return "P";
        return "F";
    }

    /**
     * Calculates overall mark: 40% coursework + 60% exam.
     */
    public static double calculateOverall(double coursework, double exam) {
        return (coursework * 0.40) + (exam * 0.60);
    }

    @Override
    public String toString() {
        return String.format("| %-8s | %-35s | %6.1f%% | %6.1f%% | %7.1f%% | %5s |",
            subjectCode, subjectName, courseworkMark, examMark, overallMark, grade);
    }
}
