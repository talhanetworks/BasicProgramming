package assignment_02;
import java.util.Scanner;
import java.util.Arrays;
public class ScoreArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] finalScore = new int[10];
        for (int i=0; i< finalScore.length; i++){
            System.out.print("Enter score for student " + (i+1) + ": ");
            finalScore[i] = scanner.nextInt();

        }
        for (int i=0; i< finalScore.length; i++){
            String status = (finalScore[i] > 70) ? "Pass" : "Fail";
            System.out.println("Student " + (i+1) + ": " + finalScore[i] + " - " + status);
        }
    }
}