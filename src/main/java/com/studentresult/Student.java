package com.studentresult;

/**
 * Represents a student entity.
 */
public class Student {
    private int studentId;
    private String studentNumber;
    private String firstName;
    private String lastName;
    private String email;
    private String programme;
    private int yearOfStudy;

    public Student(int studentId, String studentNumber, String firstName,
                   String lastName, String email, String programme, int yearOfStudy) {
        this.studentId    = studentId;
        this.studentNumber = studentNumber;
        this.firstName    = firstName;
        this.lastName     = lastName;
        this.email        = email;
        this.programme    = programme;
        this.yearOfStudy  = yearOfStudy;
    }

    // Getters
    public int    getStudentId()     { return studentId; }
    public String getStudentNumber() { return studentNumber; }
    public String getFirstName()     { return firstName; }
    public String getLastName()      { return lastName; }
    public String getFullName()      { return firstName + " " + lastName; }
    public String getEmail()         { return email; }
    public String getProgramme()     { return programme; }
    public int    getYearOfStudy()   { return yearOfStudy; }

    @Override
    public String toString() {
        return String.format("| %-12s | %-25s | %-10s | Year %d |",
            studentNumber, getFullName(), email.split("@")[0], yearOfStudy);
    }
}
