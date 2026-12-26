package com.studentmanagement.model;

/**
 * Represents a general person with common personal information.
 *
 * <p>such as {@link Student}, that require name and email properties.</p>
 *
 * @author Yogesh Lilake
 * @version 1.0
 */
public class Person {

    // properties
    private String name;
    private String email;

    /**
     * Default constructor for creating an empty Person Object.
     */
    public Person() {

    }

    /**
     * Constructs a Person object with the specified name and email.
     *
     * @param name name of the person
     * @param email email address of the person
     */
    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    /**
     * Returns the person's name.
     *
     * @return person's name
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the person's name
     *
     * @param name new name of the person
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the person's email address.
     *
     * @return person's email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Updates the person's email address
     *
     * @param email new email address of the person
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Display the person's basic details.
     */
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }

    /**
     * Returns a string representation of the Person object.
     *
     * @return formatted person information
     */
    @Override
    public String toString() {
        return "Person{" + "name=" + name +
                ", email=" + email +
                "}";
    }
}
