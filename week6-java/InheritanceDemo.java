public class InheritanceDemo {

    public static void main(String[] args) {

        // Create a Student object
        Person student = new StudentInheritance(
                "Sara", 23, "S1004", "Software Engineering"
        );

        // Create a Teacher object
        Person teacher = new Teacher(
                "Omar", 40, "Database Systems"
        );

        System.out.println("=== Day 28 - Test 2 ===");
        System.out.println("Inheritance and Polymorphism");

        // Display Student information
        System.out.println("\nStudent Information:");
        student.displayInfo();

        // Display Teacher information
        System.out.println("\nTeacher Information:");
        teacher.displayInfo();

        // Test Polymorphism
        System.out.println("\n=== Polymorphism Test ===");

        Person[] people = {student, teacher};

        for (Person person : people) {
            person.displayInfo();
        }
    }
}