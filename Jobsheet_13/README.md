# JobSheet 13 Week (15)
 ### Name: Muhammad Talha
 ### NIM : 264107020089
 ### CLass: TI-1I

 ---
 ## Objectives
• Students are able to review the concepts of one-dimensional arrays, two-dimensional arrays,
and functions in Java.
• Students are able to choose the right array structure (1D or 2D) based on the needs of a case
study.
• Students are able to separate program logic into functions that are called from main.
----
#### 1.1. Assignment 1 : Internet Speed Evaluation for One Customer
An internet service provider tests the connection speed of one customer 5 times in a row,
measured in Mbps. A value of 0 means the connection dropped (the test failed) in that attempt.
Create a program named Internet<AttendanceNo>.java with the following steps.
1. Enter the five test results one by one, store them in an array of size 5, and count the
number of failed tests (those with a value of 0).
``` java
package BasicProgramming.Jobsheet_13.assignment_01;
import java.util.Scanner;
public class Internet_24 {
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
        
    }
}
```
 #### Output:
    Test #1 (Mbps): 0
    Test #2 (Mbps): 0
    Test #3 (Mbps): 23
    Test #4 (Mbps): 32
    Test #5 (Mbps): 21
    Failed tests: 2
---
2. Calculate the average speed from the successful tests only (if all tests fail, the average is
considered 0).
``` java 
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
        
    }
}
```
##### Output:
    Test #1 (Mbps): 23
    Test #2 (Mbps): 43
    Test #3 (Mbps): 0
    Test #4 (Mbps): 98
    Test #5 (Mbps): 34
    Failed tests: 1
    Average speed (successful tests): 49.5 Mbps

---
3. Display the status ACCEPTABLE if the average is ≥ 20, otherwise NOT ACCEPTABLE. Create
a function to determine the status.
• Split Steps 2 and 3 above into two functions. The function calculateAverage takes the test
results array and the number of failed tests, then returns the average of the successful
tests. The function determineStatus takes the average value, then returns the status
ACCEPTABLE or NOT ACCEPTABLE. Both functions are called from main.

#### Programm:
``` java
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
```
#### OUTPUT:
    Test #1 (Mbps): 21
    Test #2 (Mbps): 12
    Test #3 (Mbps): 0
    Test #4 (Mbps): 89
    Test #5 (Mbps): 23
    Failed tests: 1
    Average speed (successful tests): 36.25 Mbps
    Status: ACCEPTABLE
---


