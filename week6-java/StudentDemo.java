public class StudentDemo {

    public static void main(String[] args) {

        // Create the first student object
        Student student1 = new Student();

        student1.name = "Lina";
        student1.age = 20;
        student1.studentId = "S1003";
        student1.major = "Information Technology";

        // Create the second student object
        Student student2 = new Student();

        student2.name = "Sara";
        student2.age = 22;
        student2.studentId = "S1002";
        student2.major = "Software Engineering";

        // Display student information
        System.out.println("=== Student Management System ===");

        student1.displayInfo();
        student2.displayInfo();
    }
}
