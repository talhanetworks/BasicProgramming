package IndependentAssignment_05;
import java.util.Scanner;
import java.util.Arrays;
public class Survey_24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int NUM_RESPONDENTS = 10;
        final int NUM_QUESTIONS = 6;

        int[][] survey = new int[NUM_RESPONDENTS][NUM_QUESTIONS];
        double totalOverall = 0;

        
        for (int i = 0; i < NUM_RESPONDENTS; i++) {
            System.out.println("Respondent " + (i + 1) + ":");
            double totalPerRespondent = 0;

            for (int j = 0; j < NUM_QUESTIONS; j++) {
                System.out.print("  Answer for question " + (j + 1) + " (1-5): ");
                survey[i][j] = sc.nextInt();
                totalPerRespondent += survey[i][j];
                totalOverall += survey[i][j];
            }

            double avgRespondent = totalPerRespondent / NUM_QUESTIONS;
            System.out.printf("-> Average for Respondent %d: %.2f\n\n", (i + 1), avgRespondent);
        }
        System.out.println("=================================");
        System.out.println("Average Score per Question:");
        for (int j = 0; j < NUM_QUESTIONS; j++) {
            double totalPerQuestion = 0;

            for (int i = 0; i < NUM_RESPONDENTS; i++) {
                totalPerQuestion += survey[i][j];
            }

            double avgQuestion = totalPerQuestion / NUM_RESPONDENTS;
            System.out.printf("Question %d: %.2f\n", (j + 1), avgQuestion);
        }
        System.out.println("=================================");
        double overallAverage = totalOverall / (NUM_RESPONDENTS * NUM_QUESTIONS);
        System.out.printf("Overall Average Score: %.2f\n", overallAverage);
        
        sc.close();
    }
}
    
