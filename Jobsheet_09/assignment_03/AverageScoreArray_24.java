package assignment_03;
import java.util.Scanner;
import java.util.Arrays;
public class AverageScoreArray_24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] studentScores = new int[10];
        int total = 0;
        double average;
        for (int i=0; i< studentScores.length; i++){
            System.out.print("Enter the score of Student # " + (i+1) + ": ");
            studentScores[i] = scanner.nextInt();
            total += studentScores[i];
        }
        average = (double) total / studentScores.length;
        System.out.println("The average score of the students is: " + average);
        System.out.println("TOotal Score: " + total);
         
        int highest= studentScores[0];
        int lowest= studentScores[0];
        for (int i=1; i < studentScores.length; i++){
            if (studentScores[i] > highest) highest= studentScores[i];
            if (studentScores [i] < lowest ) lowest= studentScores[i];
        }
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);


    }
}
