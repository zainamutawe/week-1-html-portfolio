import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search for a Student");
            System.out.println("4. Update Student Information");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(input.nextLine());

                switch (choice) {
                    case 1:
                        addStudent(input, students);
                        break;
                    case 2:
                        viewStudents(students);
                        break;
                    case 3:
                        searchStudent(input, students);
                        break;
                    case 4:
                        updateStudent(input, students);
                        break;
                    case 5:
                        deleteStudent(input, students);
                        break;
                    case 6:
                        System.out.println("Exiting Student Management System...");
                        break;
                    default:
                        System.out.println("Invalid choice! Please select 1-6.");
                }

            } catch (NumberFormatException e) {
                choice = 0;
                System.out.println("Invalid input! Please enter a number.");
            }

        } while (choice != 6);

        input.close();
    }

    public static void addStudent(Scanner input, ArrayList<Student> students) {
        System.out.print("Enter student name: ");
        String name = input.nextLine().trim();

        System.out.print("Enter student age: ");
        int age = Integer.parseInt(input.nextLine());

        System.out.print("Enter student ID: ");
        String id = input.nextLine().trim();

        System.out.print("Enter student major: ");
        String major = input.nextLine().trim();

        if (name.isEmpty() || id.isEmpty() || major.isEmpty() || age <= 0) {
            System.out.println("Invalid student information!");
            return;
        }

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(new Student(name, age, id, major));
        System.out.println("Student added successfully!");
    }

    public static void viewStudents(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            student.displayInfo();
        }
    }

    public static void searchStudent(Scanner input, ArrayList<Student> students) {
        System.out.print("Enter student ID to search: ");
        String id = input.nextLine().trim();

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                student.displayInfo();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public static void updateStudent(Scanner input, ArrayList<Student> students) {
        System.out.print("Enter student ID to update: ");
        String id = input.nextLine().trim();

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {

                System.out.print("Enter new name: ");
                String name = input.nextLine().trim();

                System.out.print("Enter new age: ");
                int age = Integer.parseInt(input.nextLine());

                System.out.print("Enter new major: ");
                String major = input.nextLine().trim();

                if (name.isEmpty() || major.isEmpty() || age <= 0) {
                    System.out.println("Invalid student information!");
                    return;
                }

                student.setName(name);
                student.setAge(age);
                student.setMajor(major);

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public static void deleteStudent(Scanner input, ArrayList<Student> students) {
        System.out.print("Enter student ID to delete: ");
        String id = input.nextLine().trim();

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(id)) {
                students.remove(student);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}
