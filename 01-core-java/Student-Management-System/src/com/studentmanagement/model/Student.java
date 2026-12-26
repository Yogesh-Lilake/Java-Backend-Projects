package com.studentmanagement.model;

/**
 * Represent a student in the Student Management System.
 *
 * <p>from the {@link Person} class.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class Student extends Person{

    // Properties
    private int studentId;
    private String course;
    private double marks;

    /**
     * Default constructor for creating an empty Student object.
     */
    public Student() {

    }

    /**
     * Constructs a Student object with the specific details.
     *
     * @param studentId unique identification number of the student
     * @param name name of the student
     * @param email email address of the student
     * @param course course enrolled by the student
     * @param marks marks obtained by the student
     */
    public Student(int studentId, String name, String email, String course, double marks) {
        super(name, email);
        this.studentId = studentId;
        this.course = course;
        this.marks = marks;
    }

    /**
     * Returns the course enrolled by the student
     *
     * @return student's course
     */
    public String getCourse() {
        return course;
    }

    /**
     * Updates the student's course
     *
     * @param course new course of the student
     */
    public void setCourse(String course) {
        this.course = course;
    }

    /**
     * Returns the marks obtained by the student
     *
     * @return students's marks
     */
    public double getMarks() {
        return marks;
    }

    /**
     * Updates the student's marks
     *
     * @param marks new marks of the student
     */
    public void setMarks(double marks) {
        this.marks = marks;
    }

    /**
     * Returns the unique student identification number
     *
     * @return student ID
     */
    public int getStudentId() {
        return studentId;
    }

    /**
     * Display the complete student details.
     *
     * <p>to include student-specific information.</p>
     */
    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        super.displayDetails();
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
    }

    /**
     * Returns a string representation of the Student object.
     *
     * @return formatted student information
     */
    @Override
    public String toString() {
        return "Student{" +
                "ID: " + studentId +
                ", Name: " + getName() +
                ", Email: " + getEmail() +
                ", Course: " + course +
                ", Marks: " + marks
                ;

    }


}
