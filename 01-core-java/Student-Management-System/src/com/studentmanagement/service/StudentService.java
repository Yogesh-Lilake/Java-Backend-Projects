package com.studentmanagement.service;

import com.studentmanagement.model.Student;

import java.util.ArrayList;

/**
 * Provides services for managing student records.
 *
 * <p>using an ArrayList to store student records in memory.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class StudentService {

    // Empty Student Object
    private final ArrayList<Student> students = new ArrayList<>();

    /**
     * Default constructor for initializing the StudentService.
     */
    public StudentService() {

    }

    /**
     * Adds a new student to the collection.
     *
     * @param student student object to be added
     * @return true if the student is added successfully; false if the student ID already exists
     */
    public boolean addStudent(Student student) {

        if (findStudentById(student.getStudentId()) != null) {
            return false;
        }

        students.add(student);
        return true;
    }

    /**
     * Updated the details of an existing student.
     *
     * @param studentId unique ID of the student to update
     * @param name updated name of the student
     * @param email updated email address of the student
     * @param course updated course of the student
     * @param marks updated marks of the student
     *
     * @return true if the student is updated successfully; false if the student is not found
     */
    public boolean updateStudent(int studentId, String name, String email, String course, double marks) {


        Student student = findStudentById(studentId);

        if (student == null) {
            return false;
        }

        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);
        student.setMarks(marks);

        return true;
    }

    /**
     * Deletes a student from the collection using their ID.
     *
     * @param studentId unique ID of the student to delete
     * @return true if the student is deleted successfully; false if the student is not found
     */
    public boolean deleteStudent(int studentId) {

        Student student = findStudentById(studentId);

        if (student == null) {
            return false;
        }

        students.remove(student);
        return true;
    }

    /**
     * Returns a copy of the student collection.
     *
     * @return a new ArrayList containing all student records
     */
    public ArrayList<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    /**
     * Searches for a student using their unique ID.
     *
     * @param studentId ID of the student to search for
     * @return the matching Student object if found; otherwise, null
     */
    public Student findStudentById(int studentId) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId() == studentId) {
                return students.get(i);
            }
        }

        return null;
    }

    /**
     * Returns the total number of registered students.
     *
     * @return number of students in the collection
     */
    public int getNumberOfStudents() {
        return students.size();
    }
}
