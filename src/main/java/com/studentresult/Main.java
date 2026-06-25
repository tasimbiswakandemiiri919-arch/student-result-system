package com.studentresult;

import java.util.List;
import java.util.Scanner;

/**
 * Main entry point — Console menu for Student Result Management System.
 * TelOne Centre for Learning | Tasimbiswa Kandemiiri
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();
    private static final ResultDAO  resultDAO  = new ResultDAO();

    public static void main(String[] args) {
        printBanner();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1  -> studentMenu();
                case 2  -> resultMenu();
                case 3  -> reportsMenu();
                case 0  -> running = false;
                default -> System.out.println("  [!] Invalid option. Try again.");
            }
        }
        System.out.println("\n  Goodbye! Closing connection...");
        DatabaseConnection.closeConnection();
    }

    // ── Menus ─────────────────────────────────────────────────────────────

    static void printBanner() {
        System.out.println("""
            
            ╔══════════════════════════════════════════════════════╗
            ║     STUDENT RESULT MANAGEMENT SYSTEM                ║
            ║     TelOne Centre for Learning | Harare, Zimbabwe   ║
            ║     Built with Java + MySQL                         ║
            ╚══════════════════════════════════════════════════════╝
            """);
    }

    static void printMainMenu() {
        System.out.println("""
            ┌─────────────────────────────────┐
            │          MAIN MENU              │
            ├─────────────────────────────────┤
            │  1. Student Management          │
            │  2. Result Management           │
            │  3. Reports & Analytics         │
            │  0. Exit                        │
            └─────────────────────────────────┘""");
    }

    // ── Student Menu ──────────────────────────────────────────────────────

    static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("""
                
                ┌─────────────────────────────────┐
                │       STUDENT MANAGEMENT        │
                ├─────────────────────────────────┤
                │  1. Add New Student             │
                │  2. View All Students           │
                │  3. Search Student              │
                │  4. Delete Student              │
                │  0. Back                        │
                └─────────────────────────────────┘""");
            int choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1  -> addStudent();
                case 2  -> viewAllStudents();
                case 3  -> searchStudent();
                case 4  -> deleteStudent();
                case 0  -> back = true;
                default -> System.out.println("  [!] Invalid option.");
            }
        }
    }

    static void addStudent() {
        System.out.println("\n  ── Add New Student ──");
        System.out.print("  Student Number : "); String num  = scanner.nextLine().trim();
        System.out.print("  First Name     : "); String fn   = scanner.nextLine().trim();
        System.out.print("  Last Name      : "); String ln   = scanner.nextLine().trim();
        System.out.print("  Email          : "); String email= scanner.nextLine().trim();
        System.out.print("  Programme      : "); String prog = scanner.nextLine().trim();
        int year = getIntInput("  Year of Study  : ");
        scanner.nextLine();

        if (studentDAO.addStudent(num, fn, ln, email, prog, year)) {
            System.out.println("  [✓] Student added successfully!");
        } else {
            System.out.println("  [✗] Failed to add student.");
        }
    }

    static void viewAllStudents() {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("  No students found.");
            return;
        }
        System.out.println("\n  Total students: " + students.size());
        System.out.println("  | Student No.  | Name                      | Email Prefix  | Year   |");
        System.out.println("  |--------------|---------------------------|---------------|--------|");
        for (Student s : students) {
            System.out.println("  " + s);
        }
    }

    static void searchStudent() {
        System.out.print("\n  Enter student number: ");
        String num = scanner.nextLine().trim();
        Student s = studentDAO.findByStudentNumber(num);
        if (s == null) {
            System.out.println("  [!] Student not found.");
            return;
        }
        System.out.println("\n  ── Student Details ──");
        System.out.println("  Name        : " + s.getFullName());
        System.out.println("  Number      : " + s.getStudentNumber());
        System.out.println("  Email       : " + s.getEmail());
        System.out.println("  Programme   : " + s.getProgramme());
        System.out.println("  Year        : " + s.getYearOfStudy());
        System.out.printf( "  GPA         : %.2f%n", resultDAO.calculateGPA(num));
    }

    static void deleteStudent() {
        System.out.print("\n  Enter student number to delete: ");
        String num = scanner.nextLine().trim();
        System.out.print("  Are you sure? (yes/no): ");
        String confirm = scanner.nextLine().trim();
        if (confirm.equalsIgnoreCase("yes")) {
            if (studentDAO.deleteStudent(num)) {
                System.out.println("  [✓] Student deleted.");
            } else {
                System.out.println("  [✗] Student not found.");
            }
        } else {
            System.out.println("  Cancelled.");
        }
    }

    // ── Result Menu ───────────────────────────────────────────────────────

    static void resultMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("""
                
                ┌─────────────────────────────────┐
                │       RESULT MANAGEMENT         │
                ├─────────────────────────────────┤
                │  1. Add Result                  │
                │  2. View Student Results        │
                │  3. View All Subjects           │
                │  0. Back                        │
                └─────────────────────────────────┘""");
            int choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1  -> addResult();
                case 2  -> viewStudentResults();
                case 3  -> viewAllSubjects();
                case 0  -> back = true;
                default -> System.out.println("  [!] Invalid option.");
            }
        }
    }

    static void addResult() {
        System.out.println("\n  ── Add Result ──");
        System.out.print("  Student Number : "); String num  = scanner.nextLine().trim();
        System.out.print("  Subject Code   : "); String code = scanner.nextLine().trim();
        double cw   = getDoubleInput("  Coursework (%) : ");
        double exam = getDoubleInput("  Exam Mark  (%) : ");
        scanner.nextLine();
        System.out.print("  Semester       : "); String sem  = scanner.nextLine().trim();
        System.out.print("  Academic Year  : "); String year = scanner.nextLine().trim();

        double overall = Result.calculateOverall(cw, exam);
        String grade   = Result.calculateGrade(overall);
        System.out.printf("  Overall: %.1f%% | Grade: %s%n", overall, grade);

        if (resultDAO.addResult(num, code, cw, exam, sem, year)) {
            System.out.println("  [✓] Result saved successfully!");
        } else {
            System.out.println("  [✗] Failed. Check student number and subject code.");
        }
    }

    static void viewStudentResults() {
        System.out.print("\n  Enter student number: ");
        String num = scanner.nextLine().trim();
        Student s = studentDAO.findByStudentNumber(num);
        if (s == null) { System.out.println("  [!] Student not found."); return; }

        List<Result> results = resultDAO.getResultsByStudent(num);
        if (results.isEmpty()) { System.out.println("  No results found for this student."); return; }

        System.out.println("\n  Student : " + s.getFullName() + " (" + num + ")");
        System.out.println("  Programme: " + s.getProgramme());
        System.out.println();
        System.out.println("  | Code     | Subject                             | C/Work | Exam   | Overall | Grade |");
        System.out.println("  |----------|-------------------------------------|--------|--------|---------|-------|");
        for (Result r : results) {
            System.out.println("  " + r);
        }
        System.out.printf("%n  GPA: %.2f / 4.00%n", resultDAO.calculateGPA(num));
    }

    static void viewAllSubjects() {
        List<String[]> subjects = resultDAO.getAllSubjects();
        System.out.println("\n  | Code     | Subject Name                              |");
        System.out.println("  |----------|-------------------------------------------|");
        for (String[] sub : subjects) {
            System.out.printf("  | %-8s | %-41s |%n", sub[0], sub[1]);
        }
    }

    // ── Reports Menu ──────────────────────────────────────────────────────

    static void reportsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("""
                
                ┌─────────────────────────────────┐
                │       REPORTS & ANALYTICS       │
                ├─────────────────────────────────┤
                │  1. Top Performing Students     │
                │  2. Total Students              │
                │  0. Back                        │
                └─────────────────────────────────┘""");
            int choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1  -> resultDAO.printTopStudents();
                case 2  -> System.out.println("  Total students: " + studentDAO.getStudentCount());
                case 0  -> back = true;
                default -> System.out.println("  [!] Invalid option.");
            }
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────

    static int getIntInput(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number.");
            }
        }
    }

    static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  [!] Please enter a valid number.");
            }
        }
    }
}
