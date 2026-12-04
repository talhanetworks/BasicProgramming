package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class SIAKAD_Q1_24 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        System.out.print("Number of students: ");
        int numStudents = sc.nextInt();
        System.out.print("Number of courses: ");
        int numCourses = sc.nextInt();

        int[][] scores = new int[numStudents][numCourses];

        for (int i = 0; i < scores.length; i++) {
            System.out.println("Enter scores for student no. " + (i + 1));
            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for course " + (j + 1) + ": ");
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }
            System.out.println("Average score: " + totalPerStudent / scores[i].length);
        }

        System.out.println("\nAverage score of each course:");
        for (int j = 0; j < scores[0].length; j++) {
            double totalPerCourse = 0;
            for (int i = 0; i < scores.length; i++) {
                totalPerCourse += scores[i][j];
            }
            System.out.printf("Course " + (j + 1) + ": %.2f%n", totalPerCourse / scores.length);
        }
    }
}
