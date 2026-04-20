### Imagine you're creating a complex system for managing staff and students at a university. Each person in this system shares common characteristics, but students also have a unique identifier that is universal for all students.

#### - First, define a universal "identity contract" called Identifiable, which guarantees that every object conforming to this contract will have a fixed ID of type int and value 42. It's important to understand why such a field in the interface must be a constant.

#### - Second, create a general "personality template" in the form of an abstract class called Person. Person will have a mutable field called name of type String, which you can set through the constructor. It's also important to understand why a field in an abstract class can be a regular field rather than a constant, unlike in an interface.

#### - Finally, create a concrete class called Student. Student should be both a Person (inheriting the general characteristics of a person) and an Identifiable (having a unique identifier). In the Student constructor, you must specify its name. Add a printInfo() method to Student, which will display the student's name and universal ID.

```java
public class UniLauncherApp {
    public static void main(String[] args) {
        // Example usage:
        Student student = new Student("Greg Mouse");
        student.printInfo(); // displays the name and ID
    }
}
```
