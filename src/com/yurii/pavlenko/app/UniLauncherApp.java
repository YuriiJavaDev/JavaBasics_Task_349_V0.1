package com.yurii.pavlenko.app;

import com.yurii.pavlenko.university.entities.Student;

/**
 * Main application for verifying university entity logic.
 */
public class UniLauncherApp {

    public static void main(String[] args) {
        // Creating a student instance with specific name state
        Student student = new Student("Greg Mouse");

        // Displaying combined info
        student.printInfo();
    }
}