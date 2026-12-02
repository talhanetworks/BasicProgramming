package BasicProgramming.Jobsheet_13.assignment_01;
import java.util.Scanner;
public class Internet_24 {

        public static double calculateAverage(double[] testResults, int failedCount) {
         double total = 0;
         int successCount = testResults.length - failedCount;

         for (double value : testResults) {
            total += value;
        }
        if (successCount == 0) {
             return 0;
            }
         return total / successCount;
         }

         public static String determineStatus(double average) {
        if (average >= 20) {
            return "ACCEPTABLE";
        } else {
            return "NOT ACCEPTABLE";
        }
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
         double[] testResults = new double[5]; 
        int failedCount = 0;       
         for (int i = 0; i < 5; i++) {          
            System.out.print("Test #" + (i + 1) + " (Mbps): ");
        testResults[i] = sc.nextDouble(); 
      if (testResults[i] == 0) { 
            failedCount++; 
         } 
           }
                  
        System.out.println("Failed tests: " + failedCount); 


        double average = calculateAverage(testResults, failedCount);
        System.out.println("Average speed (successful tests): " + average + " Mbps");
        String status = determineStatus(average);
        System.out.println("Status: " + status);
        
    }
}
