package com.yurii.pavlenko.university.entities;

import com.yurii.pavlenko.university.base.Person;
import com.yurii.pavlenko.university.contracts.Identifiable;

/**
 * Concrete implementation representing a student.
 * Combines characteristics of a Person and the Identifiable contract.
 */
public class Student extends Person implements Identifiable {

    public Student(String name) {
        super(name);
    }

    /**
     * Displays combined information from the abstract class and the interface.
     */
    public void printInfo() {
        System.out.println("Name: " + name + ", ID: " + ID);
    }
}