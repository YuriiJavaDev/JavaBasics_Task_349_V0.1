# University Management: Abstraction vs Interfaces (JavaBasics_Task_349_V0.1)

## 📖 Description
In sophisticated systems like university management, it is crucial to distinguish between shared behaviors and shared state. This project explores the **Hybrid Inheritance** model. By using an abstract `Person` class, we manage mutable state (the student's name), while the `Identifiable` interface provides a global, immutable contract (the universal ID). This task highlights why interface fields are implicitly constants and why abstract classes are better suited for individual object properties.

## 📋 Requirements Compliance
- **Identity Contract**: Defined the `Identifiable` interface with a constant `ID = 42`.
- **Personality Template**: Created the `Person` abstract class to manage the `name` field via constructor.
- **Hybrid Implementation**: Developed the `Student` class which extends `Person` and implements `Identifiable`.
- **State Integration**: Implemented `printInfo()` to demonstrate the combination of mutable parent state and immutable interface data.

## 🚀 Architectural Stack
- Java 8+ (Abstract Classes, Interfaces, Multi-type Inheritance)

## 🏗️ Implementation Details
- **Identifiable**: A contract ensuring every entity has a fixed, constant identifier.
- **Person**: A base template for all human entities in the system.
- **Student**: A concrete implementation of a person with a mandatory identity.
- **UniLauncherApp**: The entry point for verifying student data integration.

## 📋 Expected result
```text
Name: Greg Mouse, ID: 42
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_349/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── UniLauncherApp.java
    │                 └── university/
    │                     ├── base/
    │                     │   └── Person.java
    │                     ├── contracts/
    │                     │   └── Identifiable.java
    │                     └── entities/
    │                         └── Student.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.university.entities.Student;

public class UniLauncherApp {

    public static void main(String[] args) {

        Student student = new Student("Greg Mouse");

        student.printInfo();
    }
}
```
```java
package com.yurii.pavlenko.university.contracts;

public interface Identifiable {
    int ID = 42;
}
```
```java
package com.yurii.pavlenko.university.base;

public abstract class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }
}
```
```java
package com.yurii.pavlenko.university.entities;

import com.yurii.pavlenko.university.base.Person;
import com.yurii.pavlenko.university.contracts.Identifiable;

public class Student extends Person implements Identifiable {

    public Student(String name) {
        super(name);
    }

    public void printInfo() {
        System.out.println("Name: " + name + ", ID: " + ID);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
