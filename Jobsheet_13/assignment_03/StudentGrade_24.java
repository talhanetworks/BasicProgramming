package BasicProgramming.Jobsheet_13.assignment_03;
import java.util.Scanner;
import java.util.Arrays;
public class StudentGrade_24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int totalStudents = 0;
        int passedCount = 0;
        int failedCount = 0;
        double percentage;

        while (true) {
            System.out.print("\nEnter student name: ");
            String name = input.nextLine();
            double quiz;
            while (true) {
                System.out.print("Enter Quiz score (0-100): ");
                quiz = input.nextDouble();
                if (quiz >= 0 && quiz <= 100) {
                    break;
                }
                System.out.println("Invalid score! Please enter 0-100.");
            }

            double midterm;
            while (true) {
                System.out.print("Enter Midterm score (0-100): ");
                midterm = input.nextDouble();
                if (midterm >= 0 && midterm <= 100) {
                    break;
                }
                System.out.println("Invalid score! Please enter 0-100.");
            }

            double finalExam;
            while (true) {
                System.out.print("Enter Final Exam score (0-100): ");
                finalExam = input.nextDouble();
                if (finalExam >= 0 && finalExam <= 100) {
                    break;
                }
                System.out.println("Invalid score! Please enter 0-100.");
            }
            double[] assignments = new double[5];
            double totalAssignment = 0;

            for (int i = 0; i < assignments.length; i++) {
                while (true) {
                    System.out.print("Enter Assignment #" + (i + 1) + " score (0-100): ");
                    assignments[i] = input.nextDouble();
                    if (assignments[i] >= 0 && assignments[i] <= 100) {
                        totalAssignment += assignments[i];
                        break;
                    }
                    System.out.println("Invalid score! Please enter 0-100.");
                }
            }

            double avgAssignment = totalAssignment / 5;
            double FG = calculateFinalGrade(quiz, midterm, finalExam, avgAssignment);
            String status = determineStatus(FG);
            System.out.printf("======= Student Grade Summary =======\n");
            System.out.printf("Student: %s | Final Grade: %.2f | Status: %s\n", name, FG, status);

            totalStudents++;
            if (status.equals("PASS")) {
                passedCount++;
            } else {
                failedCount++;
            }
            input.nextLine();
            System.out.print("Add another student? (y/n): ");
            String answer = input.nextLine();

            if (answer.equalsIgnoreCase("n")) {
                break;
            }
        }
        System.out.println("\n--- Class Summary ---");
        System.out.printf("Total students : %d\n", totalStudents);
        System.out.printf("Passed         : %d\n", passedCount);
        System.out.printf("Failed         : %d\n", failedCount);

        input.close();
    }
    public static double calculateFinalGrade(double quiz, double midterm, double finalExam, double avgAssignment) {
        return (0.35 * quiz) + (0.15 * midterm) + (0.30 * finalExam) + (0.20 * avgAssignment);
    }
    public static String determineStatus(double FG) {
        if (FG > 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
        
    }
}
