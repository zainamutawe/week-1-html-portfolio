public class StudentDemo {

    public static void main(String[] args) {

        // Create student objects using the constructor
        Student student1 = new Student(
                "Lina", 20, "S1003", "Information Technology"
        );

        Student student2 = new Student(
                "Sara", 22, "S1002", "Software Engineering"
        );

        // Display original student information
        System.out.println("=== Student Management System ===");

        student1.displayInfo();
        student2.displayInfo();

        // Update student information using setters
        student1.setAge(21);
        student1.setMajor("Computer Science");

        // Read student information using getters
        System.out.println("\n=== Updated Student Information ===");

        System.out.println("Student Name: " + student1.getName());
        System.out.println("Updated Age: " + student1.getAge());
        System.out.println("Student ID: " + student1.getStudentId());
        System.out.println("Updated Major: " + student1.getMajor());
    }
}
