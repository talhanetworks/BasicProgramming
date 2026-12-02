# JobSheet 13 Week (15)
 ### Name: Muhammad Talha
 ### NIM : 264107020089
 ### CLass: TI-1I

 ---
 ## Objectives
1. Students are able to review the concepts of one-dimensional arrays, two-dimensional arrays,
and functions in Java.
2. Students are able to choose the right array structure (1D or 2D) based on the needs of a case
study.
3. Students are able to separate program logic into functions that are called from main.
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
#### 1.2. Assignment 2 : Work Hours Summary for Several Employees
The HR department wants to summarize the working hours of several employees over 5 working
days. The number of employees is set at the start of the program (entered first, not added one by
one).
Create a program named Employee_<AttendanceNo>.java with the following requirements.
• Enter the number of employees, then for each employee enter the name and the working
hours for day 1 to day 5. Store all the data in a two-dimensional array of size [number of
employees][5].
• Working hours must be 0–12. If they are invalid, display “Invalid hours, please try again!” and
ask for the hours of the same day again until they are valid.
• For each employee, display the most hours worked in a single day, along with the status
OVERTIME if the total working hours > 40, otherwise NO OVERTIME.
• After all employees have been processed, also display the total working hours of all
employees for each day, and the day with the highest total working hours.
• Create two functions. The function findMaxHours takes the working hours array of one
employee, then returns the most hours worked in a single day. The function
determineOvertimeStatus takes the total working hours, then returns the status OVERTIME
or NO OVERTIME. Both functions are called from main for each employee.

``` java
package BasicProgramming.Jobsheet_13.assignment_02;
import java.util.Scanner;
import java.util.Arrays;
public class Employee_24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    Scanner input = new Scanner(System.in);
     System.out.print("Enter the number of employees: ");
        int numEmployees = sc.nextInt();
        sc.nextLine();

        String[] names = new String[numEmployees];
        int[][] hours = new int[numEmployees][5];

        for (int i = 0; i < numEmployees; i++) {
            System.out.print("\nEnter name of employee #" + (i + 1) + ": ");
            names[i] = sc.nextLine();

            for (int day = 0; day < 5; day++) {
                while (true) {
                    System.out.print("  Working hours for Day " + (day + 1) + " (0-12): ");
                    int inputHours = sc.nextInt();

                    if (inputHours >= 0 && inputHours <= 12) {
                        hours[i][day] = inputHours;
                        break;
                    } else {
                        System.out.println("Invalid hours, please try again!");
                    }
                }
            }
            sc.nextLine();
        }
        System.out.println("\n--- Employee Summary  Total, Max and Overtime Status ---");
        for (int i = 0; i < numEmployees; i++) {
            int totalHours = 0;
            for (int day = 0; day < 5; day++) {
                totalHours += hours[i][day];
            }
            int maxHours = findMaxHours(hours[i]);
            String status = determineOvertimeStatus(totalHours);

            System.out.println(names[i] + " ---> Total: " + totalHours
                    + ", (Max in a day: " + maxHours + " hours)"
                    + ", Status: " + status);
        }


        System.out.println("\n--- Daily Totals (All Employees) ---");
        int highestDayTotal = -1;
        int highestDayNumber = 1;
        int lowestDayNumber = 1;
        int lowestDayTotal = Integer.MAX_VALUE;


        for (int day = 0; day < 5; day++) {
            int dayTotal = 0;
            for (int i = 0; i < numEmployees; i++) {
                dayTotal += hours[i][day];
            }

            System.out.println("Day " + (day + 1) + ": " + dayTotal + " hours");

            if (dayTotal > highestDayTotal) {
                highestDayTotal = dayTotal;
                highestDayNumber = day + 1;
            }
            if (dayTotal < lowestDayTotal) {
                lowestDayTotal = dayTotal;
                lowestDayNumber = day + 1;
            }
            
        }

        System.out.println("Highest working hours day: Day " + highestDayNumber
                + " (" + highestDayTotal + " hours)");
        System.out.println("Lowest working hours day: Day " + lowestDayNumber
                + " (" + lowestDayTotal + " hours)");

        sc.close();
    }
    public static int findMaxHours(int[] empHours) {
        int max = empHours[0];
        for (int i = 1; i < empHours.length; i++) {
            if (empHours[i] > max) {
                max = empHours[i];
            }
        }
        return max;
    }
    public static String determineOvertimeStatus(int totalHours) {
        if (totalHours > 40) {
            return "OVERTIME";
        } else {
            return "NO OVERTIME";
        }
    }
}
```
#### OUTPUT:
    Enter the number of employees: 2

    Enter name of employee #1: Talha
     Working hours for Day 1 (0-12): 11
     Working hours for Day 2 (0-12): 12
     Working hours for Day 3 (0-12): 9
     Working hours for Day 4 (0-12): 4
     Working hours for Day 5 (0-12): 3

    Enter name of employee #2: ALyan
     Working hours for Day 1 (0-12): 11
     Working hours for Day 2 (0-12): 12
     Working hours for Day 3 (0-12): 5
     Working hours for Day 4 (0-12): 3
     Working hours for Day 5 (0-12): 6

    --- Employee Summary  Total, Max and Overtime Status ---
    Talha ---> Total: 39, (Max in a day: 12 hours), Status: NO OVERTIME
    ALyan ---> Total: 37, (Max in a day: 12 hours), Status: NO OVERTIME

    --- Daily Totals (All Employees) ---
        Day 1: 22 hours
        Day 2: 24 hours
        Day 3: 14 hours
        Day 4: 7 hours
        Day 5: 9 hours
         Highest working hours day: Day 2 (24 hours)
         Lowest working hours day: Day 4 (7 hours)

----
#### 1.3. Assignment 3 : Student Grade Summary Using Functions
A lecturer wants to summarize the final grades of the students in one class. The number of
students is not fixed in advance; after each student, the program asks “Add another student?
(y/n):”.
Create a program named StudentGrade<AttendanceNo>.java with the following requirements.
• Enter the name, the Quiz, Midterm, and Final Exam scores, and 5 Assignment scores (0–100,
ask again if invalid) for each student.
• Calculate the Final Grade (FG) = 35% Quiz + 15% Midterm + 30% Final Exam + 20% average
Assignment, then determine the status PASS if FG > 50, otherwise FAIL.
• Split the steps above into two functions. The function calculateFinalGrade takes the Quiz,
Midterm, Final Exam, and average Assignment scores, then returns the FG. The function
determineStatus takes the FG, then returns the status. Both functions are called from main.
• At the end of the program, display the number of students, the number who passed, and the
number who failed.
#### Programm:
``` java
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
```
##### OUTPUT:
    Enter student name: Faiz
    Enter Quiz score (0-100): 89
    Enter Midterm score (0-100): 79
    Enter Final Exam score (0-100): 9009
    Invalid score! Please enter 0-100.
    Enter Final Exam score (0-100): 90
    Enter Assignment #1 score (0-100): 89
    Enter Assignment #2 score (0-100): 89
    Enter Assignment #3 score (0-100): 78
    Enter Assignment #4 score (0-100): 98
    Enter Assignment #5 score (0-100): 98
    ======= Student Grade Summary =======
    Student: Faiz | Final Grade: 88.08 | Status: PASS
    Add another student? (y/n): y

    Enter student name: ata
    Enter Quiz score (0-100): 98
    Enter Midterm score (0-100): 98
    Enter Final Exam score (0-100): 98
    Enter Assignment #1 score (0-100): 7
    Enter Assignment #2 score (0-100): 89
    Enter Assignment #3 score (0-100): 89
    Enter Assignment #4 score (0-100): 89
    Enter Assignment #5 score (0-100): 87
    ======= Student Grade Summary =======
    Student: ata | Final Grade: 92.84 | Status: PASS
    Add another student? (y/n): y

    Enter student name: wali
    Enter Quiz score (0-100): 89
    Enter Midterm score (0-100): 78
    Enter Final Exam score (0-100): 78
    Enter Assignment #1 score (0-100): 68
    Enter Assignment #2 score (0-100): 68
    Enter Assignment #3 score (0-100): 79
    Enter Assignment #4 score (0-100): 76
    Enter Assignment #5 score (0-100): 76
    ======= Student Grade Summary =======
    Student: wali | Final Grade: 80.93 | Status: PASS
    Add another student? (y/n): y 

    Enter student name: jani
    Enter Quiz score (0-100): 89
    Enter Midterm score (0-100): 89
    Enter Final Exam score (0-100): 98
    Enter Assignment #1 score (0-100): 79
    Enter Assignment #2 score (0-100): 8
    Enter Assignment #3 score (0-100): 78
    Enter Assignment #4 score (0-100): 98
    Enter Assignment #5 score (0-100): 78
    ======= Student Grade Summary =======
    Student: jani | Final Grade: 87.54 | Status: PASS
    Add another student? (y/n): n

    --- Class Summary ---
    Total students : 4
    Passed         : 4
    Failed         : 0

----



