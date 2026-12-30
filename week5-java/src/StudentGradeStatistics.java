import java.util.Scanner;

public class StudentGradeStatistics {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Student Grade Statistics ===");

        System.out.print("Enter the number of students: ");
        int numberOfStudents = input.nextInt();

        if (numberOfStudents <= 0) {
            System.out.println("Please enter a valid number of students.");
            input.close();
            return;
        }

        int[] grades = new int[numberOfStudents];

        for (int i = 0; i < grades.length; i++) {

            System.out.print("Enter grade for student " + (i + 1) + ": ");
            grades[i] = input.nextInt();

            if (grades[i] < 0 || grades[i] > 100) {
                System.out.println("Invalid grade! Enter a grade between 0 and 100.");
                i--;
            }
        }

        int total = calculateTotal(grades);
        double average = calculateAverage(grades);
        int highest = findHighestGrade(grades);
        int lowest = findLowestGrade(grades);

        System.out.println("\n===== Statistics Results =====");

        System.out.println("Total Grades: " + total);
        System.out.printf("Average Grade: %.2f%n", average);
        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);

        input.close();
    }

    public static int calculateTotal(int[] grades) {

        int total = 0;

        for (int grade : grades) {
            total += grade;
        }

        return total;
    }

    public static double calculateAverage(int[] grades) {

        return (double) calculateTotal(grades) / grades.length;
    }

    public static int findHighestGrade(int[] grades) {

        int highest = grades[0];

        for (int grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }

        return highest;
    }

    public static int findLowestGrade(int[] grades) {

        int lowest = grades[0];

        for (int grade : grades) {
            if (grade < lowest) {
                lowest = grade;
            }
        }

        return lowest;
    }
}

