package com.studentmanagement;

import com.studentmanagement.model.Student;
import com.studentmanagement.service.StudentService;
import com.studentmanagement.util.InputUtil;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Entry point of the Student Management System.
 *
 * <p>student management operations.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class Main {

    private final Scanner scanner;
    private final StudentService studentService;

    /**
     * Initializes the Scanner and StudentService objects.
     */
    public Main() {
        scanner = new Scanner(System.in);
        studentService = new StudentService();
    }

    /**
     * Main method that starts the Student Management System.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        Main main = new Main();

        main.start();
    }

    /**
     * Starts the application and display the main menu.
     */
    public void start() {
        int choice;

        do {
            displayMenu();

            choice = InputUtil.readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewAllStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Exiting Program");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-6.");
            }
        } while (choice != 6);

        scanner.close();
    }

    /**
     * Display the main application menu.
     */
    private void displayMenu() {
        System.out.println("==== STUDENT MANAGEMENT SYSTEM ====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("====================================");

    }

    /**
     * Collects student information and adds a new student.
     */
    private void addStudent() {
        System.out.println("\n--- ADD STUDENT ---");
        int studentId = InputUtil.readInt(scanner, "Enter Student ID: ");

        if (studentService.findStudentById(studentId) != null) {
            System.out.println("Student already exists!");
            return;
        }

        String name = InputUtil.readString(scanner, "Enter Student Name: ");
        String email = InputUtil.readEmail(scanner, "Enter Student Email: ");
        String course = InputUtil.readString(scanner, "Enter Student Course: ");
        double marks = InputUtil.readMarks(scanner, "Enter Student Marks: ");

        Student student = new Student(studentId, name, email, course, marks);

        if (studentService.addStudent(student)) {
            System.out.println("\nStudent added successfully!");
        } else {
            System.out.println("\nUnable to add student!");
        }
    }

    /**
     * Retrieves and displays all registered student records.
     */
    private void viewAllStudents() {
        System.out.println("\n--- VIEW ALL STUDENTS ---");

        if (studentService.getNumberOfStudents() == 0) {
            System.out.println("No Students found!");
            return;
        }

        ArrayList<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student student : students) {
            System.out.println("------------------------------");
            student.displayDetails();
        }

        System.out.println("------------------------------");
        System.out.println("Total Students: " + studentService.getNumberOfStudents());
    }

    /**
     * Searches for a student using their unique student ID.
     */
    private void searchStudent() {
        System.out.println("\n--- SEARCH STUDENT ---");

        if (studentService.getNumberOfStudents() == 0) {
            System.out.println("No Students found!");
            return;
        }

        int studentId = InputUtil.readInt(scanner, "Enter Student ID: ");

        Student student = studentService.findStudentById(studentId);

        if (student != null) {
            System.out.println("Student Found!");

            student.displayDetails();

        } else {
            System.out.println("Student not found!");
        }
    }

    /**
     * Updates the details of an existing student.
     */
    private void updateStudent() {
        System.out.println("\n--- UPDATE STUDENT ---");

        if (studentService.getNumberOfStudents() == 0) {
            System.out.println("No Students found!");
            return;
        }

        int studentId = InputUtil.readInt(scanner, "Enter Student ID: ");

        Student existingStudent = studentService.findStudentById(studentId);

        if (existingStudent == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\n Current Student Details:");
        existingStudent.displayDetails();

        System.out.println("\nEnter Updated Details:");
        String name = InputUtil.readString(scanner, "Enter New Name: ");
        String email = InputUtil.readEmail(scanner, "Enter New Email: ");
        String course = InputUtil.readString(scanner, "Enter New Course: ");
        double marks = InputUtil.readMarks(scanner, "Enter New Marks: ");

        boolean updated = studentService.updateStudent(studentId, name, email, course, marks);

        if (updated) {
            System.out.println("\nStudent updated successfully!");
        } else {
            System.out.println("\nUnable to update student!");
        }
    }


    /**
     * Deletes an existing student after obtaining user confirmation.
     *
     * <p>allows the user to cancel the operation.</p>
     */
    private void deleteStudent() {
        System.out.println("\n--- DELETE STUDENT ---");

        if (studentService.getNumberOfStudents() == 0) {
            System.out.println("No Students found!");
            return;
        }

        int studentId = InputUtil.readInt(scanner, "Enter Student ID: ");

        Student existingStudent = studentService.findStudentById(studentId);

        if (existingStudent == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\nStudent Details:");
        existingStudent.displayDetails();

        String confirmation = InputUtil.readString(scanner, "\nAre you sure you want to delete? (yes/no): ");

        if (confirmation.equalsIgnoreCase("yes")) {
            boolean deleted = studentService.deleteStudent(studentId);

            if (deleted) {
                System.out.println("\nStudent delete successfully!");
            } else {
                System.out.println("\nUnable to delete student!");
            }
        } else {
            System.out.println("Delete operation cancelled!");
        }
    }
}