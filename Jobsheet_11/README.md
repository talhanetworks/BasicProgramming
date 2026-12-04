 # JobSheet 11 Week (12)
 #### Name: Muhammad Talha
 #### NIM : 264107020089
 #### CLass: TI-1I

 ---
 ## A. Learning Outcomes
After completing this jobsheet, students are able to:
• Declare, instantiate, and initialize 2-dimensional arrays in Java.
• Access and fill elements of a 2-dimensional array using row and column indices.
• Process 2-dimensional arrays with nested loops, using both for and foreach.
• Create 2-dimensional arrays whose rows have different lengths (*jagged arrays*).
• Compute row averages and column averages in a real case study
#### Step-by-Step Instructions
Each experiment is divided into small steps. Complete them in order. Green lines in the code
mark parts that are new or need extra attention.
----
#### Experiment 1: Declaration, Initialization, and Displaying a 2-Dimensional
Array
In this experiment you write a program that stores the names of the audience in a mini cinema.
The hall has 4 rows and 2 columns of seats.
Step 1: Create the file and the program skeleton
Open a text editor, create a new file named Cinema<StudentNo>.java, and write the skeleton
below.
Step 2: Create the String array audience.
Step 3: Fill in every element
Fill the elements of audience according to the list below

##### Program:
``` java
package BasicProgramming.Jobsheet_11.assignment_01;
import java.util.Scanner;
import java.util.Arrays;
public class Experiment_01 {
    public static void main(String[] args) {    
        Scanner input = new Scanner(System.in);
        String audience [][] = new String[4][2];
        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";
        // now print 

        System.out.println(audience.length); // to get the number of rows


        for (int i=0; i<audience.length; i++){
            System.out.println("Length of row " + (i+1) + ": " + audience[i].length);}

         System.out.println(audience.length);
          for (String[] rowAudience : audience){
            System.out.println("Row lenght: " + rowAudience.length);
        } 

        // Add code to display the names in row 3 (index 2) using a for loop. Compile, run, and observe the result.
        System.out.println("Audience in row 3: ");
        for (int i=0; i<audience[2].length; i++){
            System.out.println(audience[2][i]);

        // 9. Modify the code in Question 8 to use a foreach loop. Compile, run, and observe the result.
        System.out.println("Audience in row 3:");
        for (String name : audience[2]){
            System.out.println(name);

        }
        // 10. Modify the code in Question 9 to display the audience of every row. Use String.join(),compile, run, and observe the result.

        for (int j = 0 ;  j < audience.length; j++){
            System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ",audience[i]));

        }



        }
        System.out.println(audience[0].length); 
        System.out.println(audience[1].length); 
        System.out.println(audience[2].length);
        System.out.println(audience[3].length);

        System.out.printf("%s \t %s\n",audience[0][0],audience[0][1]);
        System.out.printf("%s \t %s\n",audience[1][0],audience[1][1]);
        System.out.printf("%s \t %s\n",audience[2][0],audience[2][1]);
        System.out.printf("%s \t %s\n",audience[3][0],  audience[3][1]);
    }


}
```
#### Out Put:
    4
    Length of row 1: 2
    Length of row 2: 2
    Length of row 3: 2
    Length of row 4: 2
    4
    Row lenght: 2
    Row lenght: 2
    Row lenght: 2
    Row lenght: 2
    Audience in row 3: 
    Eka
    Audience in row 3:
    Eka
    Farhan
    Audience in row 1: Amin, Bena
    Audience in row 1: Amin, Bena
    Audience in row 1: Amin, Bena
    Audience in row 1: Amin, Bena
    Farhan
    Audience in row 3:
    Eka
    Farhan
    Audience in row 2: Candra, Dela
    Audience in row 2: Candra, Dela
    Audience in row 2: Candra, Dela
    Audience in row 2: Candra, Dela
    2
    2
    2
    2
    Amin     Bena
    Candra   Dela
    Eka      Farhan
    Gisel    Hana

##### Questions & answers:
Questions for Experiment 1
1. Must the elements of an array be filled in order, starting from index 0? Explain!
2. Temporarily comment out the line audience[3][1] = "Hana";, then compile and run again.
What is printed for row 4 now? Explain using the default values of arrays.
3. Restore the line you commented out in Question 2. Why is it important to fill every element
before the array is displayed?
4. Add the following code after Step 4. Explain the purpose of audience.length and
audience[0].length!
1 System.out.println(audience.length);
2 System.out.println(audience[0].length);
3 System.out.println(audience[1].length);
4 System.out.println(audience[2].length);
5 System.out.println(audience[3].length);
Code 6: length of the array and length of each row
5. Do audience[0].length, audience[1].length, audience[2].length, and audience[3].length
have the same value? Why?
6. Modify the code in Question 4 to display the length of every row using a for loop. Compile,
run, and observe the result.
1 System.out.println(audience.length);
2
3 for (int i = 0; i < audience.length; i++) {
4 System.out.println("Length of row " + (i + 1) + ": " +
audience[i].length);
5 }
Code 7: length of every row with a for loop
7. Modify the code in Question 5 to display the length of every row using a foreach loop.
Compile, run, and observe the result.
1 System.out.println(audience.length);
2
3 for (String[] rowAudience : audience) {
4 System.out.println("Row length: " + rowAudience.length);
5 }
Code 8: length of every row with a foreach loop
8. Add code to display the names in row 3 (index 2) using a for loop. Compile, run, and
observe the result.
1 System.out.println("Audience in row 3: ");
2
3 for (int i = 0; i < audience[2].length; i++) {
4 System.out.println(audience[2][i]);
9. Modify the code in Question 8 to use a foreach loop. Compile, run, and observe the result.
1 System.out.println("Audience in row 3: ");
2
3 for (String name : audience[2]) {
4 System.out.println(name);
5 }
Code 10: audience in row 3 with a foreach loop
10. Modify the code in Question 9 to display the audience of every row. Use String.join(),
compile, run, and observe the result.
1 for (int i = 0; i < audience.length; i++) {
2 System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ",
audience[i]));
3 }
Code 11: audience of every row with String.join()
11. In your opinion, what are the advantages and disadvantages of a foreach loop compared to
a for loop?
12. What is the maximum row index of the array audience? Where does this value come from?
13. What is the maximum column index of the array audience? Is it the same for every row?
14. What does String.join() do? Explain the parameters it receives

##### Answers:
1. the element of an array must be filled in order starting from index 0 because arrays are indexed data starting form 0. if you skip one of then then it will be null. so it might cease an error if you try to access the null value.

2. commenting out the audience[3][1] = "Hana"; line will cause an error when trying to print audience[3][1] because it will be null. the defult value for String in arrays is null. so when you try to print it, it will cause a NullPointerException error.

3. this is important to fill every element before the array display because if you want to display the array one element is null, it will casue an error.the defult value is null for String.
        
4. the purpose of audience.length is to get the number of the rows in the 2D array.the output is "4" and the audienve[0].lenght and other audience[i].length is to get the number of columns in the 2D array. the output is "2" for each of them.
        
5. the audience[1].length and other like [1],[2],[3] is the same value because the number of columns in each row is the same. the output is "2" for each of them.

6. the program is been modified to for loop to print the length of rows.

7. Modify the program that print the loop on foreach loop.

11. Foreach is shorter, cleaner, and avoids index errors, but it has no access to the index and can't modify elements or control iteration. A for loop is more flexible but longer and more error-prone.

12. audience.length - 1. It comes from the number of rows the array was declared with (indexes start at 0).

13. audience[row].length - 1. It is not always the same for every row, because rows in a 2D array can have different lengths.

14. String.join(delimiter, elements) joins multiple strings into one, with the delimiter placed between them. The first parameter is the separator, and the second is the strings (or an array/list of strings) to join.
----

#### Experiment 2: Scanner and Loops for Input and Output of a 2-Dimensional
Array
This experiment continues Experiment 1. The audience data is now entered from the keyboard
using Scanner.
Step 1: Create the file and the program structure
Create a new file CinemaWithScanner<StudentNo>.java, then write the program skeleton with an
import for Scanner.
#### Program:
``` java
package BasicProgramming.Jobsheet_11.assignment_02;
import java.util.Scanner;
public class Experiment_02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int row , col;
        String name, choice;
        String audience [][] = new String[4][2];
        while(true){
            System.out.print("Enter name: ");
            name = input.nextLine();
            System.out.print("Enter row: ");
            row = input.nextInt();
            System.out.print("Enter column: ");
            col = input.nextInt(); 

            audience[row-1][col-1] = name;
            System.out.print("Add another audience member? (y/n): ");
            choice = input.next();

            if (choice.equalsIgnoreCase("n")){
                break;
            }
            input.nextLine();
        }
    }
}
```
#### Out Put:
    Enter name: aku\
    Enter row: 2
    Enter column: 1
    Add another audience member? (y/n): y
    Enter name: talha
    Enter row: 2
    Enter column: 2
    Add another audience member? (y/n): y
    Enter name: sehan 
    Enter row: 4
    Enter column: 2
    Add another audience member? (y/n): n
##### Questions 
1. Must the elements of an array be filled from Scanner in order, starting from index 0?
Explain!
2. Modify the program so that it shows the following menu:
Menu Function
1 Enter audience data
2 Show the audience list
3 Exit
3. Modify the program to handle a row or column number that does not exist (for example
row 7 or column 0).
4. In menu 1, display a warning if the chosen seat is already taken by another audience
member, then ask for the row and column again.
5. In menu 2, if a seat is empty (null), display *** instead of null.

##### Answers:
1. the elements of an array filled form scanner in order starting from 0 bcs arrays are indexed data starting from 0. if you skip one of them then it will be null. so it might cause an error if you try to access the null value.

###### Question 2,3,4,5. updated program is gieven:
``` java
package BasicProgramming.Jobsheet_11.assignment_02;
import java.util.Scanner;
public class Experiment_02 {
    public static void main(String[] args) {
        // Scanner input = new Scanner(System.in);
        // int row , col;
        // String name, choice;
        // String audience [][] = new String[4][2];
        // while(true){
        //     System.out.print("Enter name: ");
        //     name = input.nextLine();
        //     System.out.print("Enter row: ");
        //     row = input.nextInt();
        //     System.out.print("Enter column: ");
        //     col = input.nextInt(); 

        //     audience[row-1][col-1] = name;
        //     System.out.print("Add another audience member? (y/n): ");
        //     choice = input.next();

         Scanner input = new Scanner(System.in);
        int menu, row, col;
        String name, choice;
        String[][] audience = new String[4][2];   // 4 rows, 2 columns

        while (true) {
            // show the menu and read the user's choice
            System.out.println("\n=== MENU ===");
            System.out.println("1. Add audience");
            System.out.println("2. Show audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu: ");
            menu = input.nextInt();
            input.nextLine();   

                       if (menu == 1) {
                while (true) {
                    System.out.print("Enter name: ");
                    name = input.nextLine();
                    System.out.print("Enter row (1-4): ");
                    row = input.nextInt();
                    System.out.print("Enter column (1-2): ");
                    col = input.nextInt();
                    input.nextLine();   
                   

                    if (row < 1 || row > 4 || col < 1 || col > 2) {
                        System.out.println("Invalid seat! Row must be 1-4 and column 1-2.");
                    } else {
                        audience[row - 1][col - 1] = name;   
                        
                    }

                    System.out.print("Add another audience member? (y/n): ");
                    choice = input.nextLine();
                    if (choice.equalsIgnoreCase("n")) {
                        break;      
                    }
                }
            } else if (menu == 2) {
                System.out.println("\n=== AUDIENCE LIST ===");
                for (int i = 0; i < audience.length; i++) {
                    for (int j = 0; j < audience[i].length; j++) {
                        if (audience[i][j] == null) {
                            System.out.print("-\t");                  // empty seat
                        } else {
                            System.out.print(audience[i][j] + "\t");
                        }
                    }
                    System.out.println();
                }
            } else if (menu == 3) {
                System.out.println("Program exited.");
                break;      
                
            } else {
                System.out.println("Invalid menu choice!");
            }
        }

            input.nextLine();
        }
    }
```
##### OutPut:
    === MENU ===
    1. Add audience
    2. Show audience list
    3. Exit
    Choose menu: 1
    Enter name: Talha
    Enter row (1-4): 3
    Enter column (1-2): 2
    Add another audience member? (y/n): y
    Enter name: wali
    Enter row (1-4): 3
    Enter column (1-2): 1
    Add another audience member? (y/n): y
    Enter name: shehan
    Enter row (1-4): 1
    Enter column (1-2): 2
    Add another audience member? (y/n): y
    Enter name: janteroz
    Enter row (1-4): 1
    Enter column (1-2): 2
    Add another audience member? (y/n): n

    === MENU ===
    1. Add audience
    2. Show audience list
    3. Exit
    Choose menu: 2

    === AUDIENCE LIST ===
    -       janteroz
    -       -
    wali    Talha
    -       -

    === MENU ===
    1. Add audience
    2. Show audience list
    3. Exit
    Choose menu: 3
    Program exited.

--- 
#### Experiment 3: 2-Dimensional Array with Rows of Different Lengths
In this experiment you create a 2-dimensional array in which each row has a different number of
columns.
Step 1: Create the file and the program skeleton
Create a new file Numbers<StudentNo>.java, then write the skeleton of main(). Also add import
java.util.Arrays;, because the program uses Arrays.
Step 2: Declare and instantiate a jagged array
Create a 2-dimensional array named myNumbers with int elements. The array has 3 rows. The first
row has 5 columns, the second row has 3 columns, and the third row has 1 column.

##### Program:
``` java
package assignment_03;
import java.util.Scanner;
import java.util.Arrays;
public class Number_24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];
        for (int i=0; i< myNumbers.length; i++){
            System.out.println(Arrays.toString(myNumbers[i]));
        }
    }
}
```
#### OutPut:
    [0, 0, 0, 0, 0]
    [0, 0, 0]
    [0]

##### Questions:
1. What does Arrays.toString() do?
2. In Code 16, Arrays.toString() is called on myNumbers[i]. Change the call to
Arrays.toString(myNumbers), then compile and run the program. What is displayed?
Explain.
3. Also run System.out.println(Arrays.deepToString(myNumbers));. Compare the result with
Code 16. Why is deepToString() needed for a 2-dimensional array?
4. What is the default value of an array element of type int?
5. Add the following code to display the length of each row. Compile and run it, then observe
the result.
1 for (int i = 0; i < myNumbers.length; i++) {
2 System.out.println("Length of row " + (i + 1) + ": " +
myNumbers[i].length);
3 }
Code 17: length of each row
6. The array myNumbers has a different length for each row. Can the length of an array be
changed after it has been instantiated? Explain.
7. After instantiation, run myNumbers[0] = new int[7];, then print myNumbers.length and
myNumbers[0].length. Which value changes? Why?

##### Answers:
1. It converts a 1-dimensional array into a readable String, showing all elements inside square brackets separated by commas, e.g. [0, 0, 0].
2. It prints something like [[I@1b6d3586, [I@4554617c,   [I@74a14482]. Each element of myNumbers is itself an array (an object), so toString() prints each inner array's memory reference (type + hash code) instead of its contents.
3. It prints [[0, 0, 0, 0, 0], [0, 0, 0], [0]]. It goes "deep" into nested arrays and prints the actual values of every inner array in one call, while toString() only handles one level and shows references for inner arrays.
4. The default value is 0
5.  Length of row 1: 5
    Length of row 2: 3
    Length of row 3: 1
6. No. Once an array is created, its length is fixed. To get a different size, you must create a new array (and copy the values if needed).
7. myNumbers.length    -> 3  (unchanged)
   myNumbers[0].length -> 7  (changed)

myNumbers.length stays 3 because the outer array still has 3 rows. myNumbers[0].length becomes 7 because we assigned a brand-new array of size 7 to row 0 (the old 5-element array is discarded, not resized).

----
#### Experiment 4: SIAKAD Case Study
In the Academic Information System (SIAKAD), a lecturer enters the scores of three courses,
namely Programming Fundamentals, Mathematics, and CTPS, for 4 students
Step 1: Create the file and the program skeleton
Create a new file SIAKAD<StudentNo>.java, then write the skeleton of main() with an import and a
Scanner declaration.
Step 2. Declare the scores array
Create an int array named scores with 4 rows (students) and 3 columns (courses).
Step 3: Fill the scores with Scanner and a nested loop
Step 4: Compute and display the average of each student
Modify Step 3 so that the average score of each student is also displayed
Step 5: Compute and display the average of each course
Add the following code after the loop in Step 4. The average of a course is computed by adding up
a column, then dividing by the number of students.

##### Program:
``` java
package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class SIAKAD_24 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int [][] scores = new int[4][3];
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Enter scores for student no. " + (i + 1));
            double totalPerStudent = 0;
            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for course " + (j + 1) + ": ");
                scores[i][j] = input.nextInt();
                totalPerStudent += scores[i][j];
            }
            System.out.printf("Average score: %.2f%n", totalPerStudent / scores[i].length);
        }
        System.out.println("\n========================================");
        System.out.println("Average score of each course:");
        for (int j = 0; j < scores[0].length; j++) {
            double totalPerCourse = 0;
            for (int i = 0; i < scores.length; i++) {
                totalPerCourse += scores[i][j];
            }
            System.out.printf("Course " + (j + 1) + ": %.2f%n", totalPerCourse / scores.length);
        }
        
    }
}
```
##### OUtPUT:
    Enter scores for student no. 1
    Score for course 1: 9
    Score for course 2: 09
    Score for course 3: 09
    Average score: 9.00
    Enter scores for student no. 2
    Score for course 1: 90
    Score for course 2: 98
    Score for course 3: 98
    Average score: 95.33
    Enter scores for student no. 3
    Score for course 1: 89
    Score for course 2: 87
    Score for course 3: 87
    Average score: 87.67
    Enter scores for student no. 4
    Score for course 1: 89
    Score for course 2: 89
    Score for course 3: 89
    Average score: 89.00

    ========================================
    Average score of each course:
    Course 1: 69.25
    Course 2: 70.75
    Course 3: 70.75

#### Questions:
1. What if the number of students and the number of courses change? Modify the SIAKAD
program so that both numbers can be decided while the program runs.
##### Ansswes:
1. ###### Program:
``` java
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
```
##### OutPUt:
    Number of students: 3
    Number of courses: 2
    Enter scores for student no. 1
    Score for course 1: 90
    Score for course 2: 99
    Average score: 94.5
    Enter scores for student no. 2
    Score for course 1: 89
    Score for course 2: 09
    Average score: 49.0
    Enter scores for student no. 3
    Score for course 1: 09
    Score for course 2: 89
    Average score: 49.0

    Average score of each course:
    Course 1: 62.67
    Course 2: 65.67
----
2. Unentered scores default to 0 and pull the average down (80 and 90 with one missing score gives 56.7 instead of 85). Yes, the program should distinguish "not entered" from "0", for example by using Integer[][] with null, or -1, and skipping those values when averaging.

----
##### Independent Assignment (75 minutes)
Implement the flowchart of the survey exercise from the Programming Fundamentals (theory)
slides in a Java program. The survey data consists of 10 respondents and 6 questions with
answers from 1 to 5. The program must:
• store the survey results in a 2-dimensional array;
• display the average score for each respondent;
• display the average score for each question;
• display the overall average score.

##### D. Reflection
1. Name two real-world situations that can be modeled with a 2-dimensional array, and
explain what the rows and columns represent.
2. What is the main difference between a square 2-dimensional array and a jagged array?
Give one example use case for each.
3. In which part of this jobsheet did you make index mistakes most often? How can you
prevent them?


#### Code:
``` java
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
```
#### OutPut:
    Respondent 1:
     Answer for question 1 (1-5): 4
     Answer for question 2 (1-5): 3
     Answer for question 3 (1-5): 4
     Answer for question 4 (1-5): 2
     Answer for question 5 (1-5): 3
     Answer for question 6 (1-5): 4
    -> Average for Respondent 1: 3.33

    Respondent 2:
      Answer for question 1 (1-5): 3
      Answer for question 2 (1-5): 2
      Answer for question 3 (1-5): 3
      Answer for question 4 (1-5): 5
      Answer for question 5 (1-5): 2
      Answer for question 6 (1-5): 3
    -> Average for Respondent 2: 3.00

    Respondent 3:
      Answer for question 1 (1-5): 5
      Answer for question 2 (1-5): 3
      Answer for question 3 (1-5): 2
      Answer for question 4 (1-5): 4
      Answer for question 5 (1-5): 1
      Answer for question 6 (1-5): 3
    -> Average for Respondent 3: 3.00

    Respondent 4:
      Answer for question 1 (1-5): 4
      Answer for question 2 (1-5): 2
      Answer for question 3 (1-5): 
    3
      Answer for question 4 (1-5): 43
      Answer for question 5 (1-5): 2
      Answer for question 6 (1-5): 1
    -> Average for Respondent 4: 9.17

    Respondent 5:
      Answer for question 1 (1-5): 3
      Answer for question 2 (1-5): 2
      Answer for question 3 (1-5): 3
      Answer for question 4 (1-5): 2
      Answer for question 5 (1-5): 4
      Answer for question 6 (1-5): 5
    -> Average for Respondent 5: 3.17

    Respondent 6:
      Answer for question 1 (1-5): 2
      Answer for question 2 (1-5): 3
      Answer for question 3 (1-5): 4
      Answer for question 4 (1-5): 2
      Answer for question 5 (1-5): 42
      Answer for question 6 (1-5): 
    2
    -> Average for Respondent 6: 9.17

    Respondent 7:
      Answer for question 1 (1-5): 4
      Answer for question 2 (1-5): 2
      Answer for question 3 (1-5): 4
      Answer for question 4 (1-5): 5
      Answer for question 5 (1-5): 2
      Answer for question 6 (1-5): 3
    -> Average for Respondent 7: 3.33

    Respondent 8:
      Answer for question 1 (1-5): 1
      Answer for question 2 (1-5): 3
      Answer for question 3 (1-5): 3
      Answer for question 4 (1-5): 42
      Answer for question 5 (1-5): 2
      Answer for question 6 (1-5): 3
    -> Average for Respondent 8: 9.00

    Respondent 9:
      Answer for question 1 (1-5): 4
      Answer for question 2 (1-5): 2
      Answer for question 3 (1-5): 3
      Answer for question 4 (1-5): 4
      Answer for question 5 (1-5): 2
      Answer for question 6 (1-5): 3
    -> Average for Respondent 9: 3.00

    Respondent 10:
      Answer for question 1 (1-5): 42
      Answer for question 2 (1-5): 3
      Answer for question 3 (1-5): 2
      Answer for question 4 (1-5): 3
      Answer for question 5 (1-5): 2
      Answer for question 6 (1-5): 3
    -> Average for Respondent 10: 9.17

    =================================
    Average Score per Question:
    Question 1: 7.20
    Question 2: 2.50
    Question 3: 3.10
    Question 4: 11.20
    Question 5: 6.20
    Question 6: 3.00
    =================================
    Overall Average Score: 5.53

---




 