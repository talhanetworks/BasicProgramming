package assignment_05;
import java.util.Scanner;
import java.util.Arrays;
public class ManagingStudentsScores_24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of student scores: ");
        int n = input.nextInt();

        int[] scores = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter score for student " + (i + 1) + ": ");
            scores[i] = input.nextInt();
        }

        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        double average = (double) sum / n;

        int highest = scores[0];
        int lowest = scores[0];

        for (int score : scores) {
            if (score > highest) {
                highest = score;
            }
            if (score < lowest) {
                lowest = score;
            }
        }
        System.out.println("\nAverage score : " + average);
        System.out.println("Highest score : " + highest);
        System.out.println("Lowest score  : " + lowest);

        int passingScore = 60;

        System.out.println("\nAll scores and status:");
        System.out.println("---------------------------");
        System.out.println("No.\tScore\tStatus");
        System.out.println("---------------------------");

        for (int i = 0; i < n; i++) {
            String status = (scores[i] >= passingScore) ? "Pass" : "Fail";
            System.out.println((i + 1) + "\t" + scores[i] + "\t" + status);
        }

        input.close();
    }
}
    
    

