import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class CollectionsDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ArrayList to store student names
        ArrayList<String> students = new ArrayList<>();

        // HashMap to store student names and grades
        HashMap<String, Double> grades = new HashMap<>();

        System.out.println("=== Day 29 - Collections and Exceptions ===");

        // Add students
        students.add("Lina");
        students.add("Sara");
        students.add("Ahmad");

        // Add student grades
        grades.put("Lina", 95.0);
        grades.put("Sara", 88.0);
        grades.put("Ahmad", 76.0);

        // Display students
        System.out.println("\nStudent List:");

        for (String student : students) {
            System.out.println(student);
        }

        // Display student grades
        System.out.println("\nStudent Grades:");

        for (String student : grades.keySet()) {
            System.out.println(student + ": " + grades.get(student));
        }

        // Handle invalid input using try-catch
        System.out.println("\n=== Add a New Student Grade ===");

        try {
            System.out.print("Enter student name: ");
            String name = input.nextLine();

            System.out.print("Enter student grade: ");
            double grade = Double.parseDouble(input.nextLine());

            if (name.trim().isEmpty()) {
                throw new IllegalArgumentException("Student name cannot be empty.");
            }

            if (grade < 0 || grade > 100) {
                throw new IllegalArgumentException("Grade must be between 0 and 100.");
            }

            students.add(name);
            grades.put(name, grade);

            System.out.println("Student added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a numeric grade.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());

        }

        // Display updated student list
        System.out.println("\nUpdated Student Grades:");

        for (String student : grades.keySet()) {
            System.out.println(student + ": " + grades.get(student));
        }

        input.close();
    }
}
