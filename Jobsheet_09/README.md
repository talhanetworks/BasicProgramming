 # JobSheet 09 Week (10)
 ### Name: Muhammad Talha
 ### NIM : 264107020089
 ### CLass: TI-1I

 ---
 ## Objectives
• Students are able to understand the concept of one-dimensional arrays and how to declare, initialize,
and access their elements in the Java programming language.
• Students are able to write programs that use one-dimensional arrays to store and process data,
including the use of for and foreach loops.
• Students are able to apply arithmetic operations to array elements, such as calculating the total,
average, highest value, and lowest value.
• Students are able to apply simple searching and sorting algorithms to one-dimensional arrays.
• Students are able to apply one-dimensional arrays to solve case studies that are relevant to campus
life and everyday situations.

----
#### 3. Lab Exercises
3.1. Experiment 1: Declaring, Initializing, Filling, and Displaying Array Elements
Experiment Duration: 30 minutes
1. Open VS Code. Create a new file (File > New File), then save it with the name
NumberArray<RollNumber>.java
2. Create an integer array named numbers with a capacity of 4 elements:
3. Fill each element of the numbers array with the values 5, 13, -7, 17:
4. Display all of its elements on the screen using a for loop:
5. As an enrichment exercise, also display the contents of the array using a foreach loop, and compare
it with displaying the array directly using the helper method Arrays.toString():

``` java
package BasicProgramming.Jobsheet_09.assignment_01;
import java.util.Scanner;
import java.util.Arrays;
public class Task01_24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] numbers = new int[4];
        numbers[0] = 5;
        numbers[1] = 13;
        numbers[2] = -7;
        numbers[3] = 17;
        
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        for (int number : numbers){
            System.out.println(number);
        }
        System.out.println(Arrays.toString(numbers));




    }
}
```

###  Output:
    numbers[0] = 5
    numbers[1] = 13
    numbers[2] = -7
    numbers[3] = 17
    5
    13
    -7
    17
    [5, 13, -7, 17]

#### Experiment 1 Questions and Answers:
1. If the elements of the numbers array are changed to 5.0, 12867, 7.5, 2000000, what 
happens? Why does this happen?  
  Answer: The program will show a compilation error because the array uses the int data type, 
  which only stores whole numbers. Values such as 5.0 and 7.5 are decimal numbers, so they 
  cannot be directly assigned to an integer array. To store these values, we should use the 
  double data type instead. 
2. Modify the program above by initializing the array elements at the same time the array 
is declared (without new int[4] and without filling the elements one by one). 
  Answer: We can initialize all array elements directly when declaring the array by using curly 
  brackets {}. This method is shorter and easier because we do not need to assign each 
  element separately. 
3. Change the display statement in step 4 to the following: System.out.println("numbers[" 
+ i + "] = " + numbers[i] + ", doubled = " + (numbers[i] * 2)); What is the output of the 
program? Explain the meaning of the statement.  
  Answer: This statement displays the array index, the original value, and the value multiplied by 
  two. The expression numbers[i] * 2 calculates double the current array element. It only 
  displays the calculated result without changing the original array values. 
4. If the condition in the for loop above is changed to i <= 4, what is the output of the 
program? Why?  
  Answer: If the loop condition changes to i <= 4, the program will display the four array elements 
  first. However, when i becomes 4, the program will show an 
  ArrayIndexOutOfBoundsException error because the array only has indexes from 0 to 3. This 
  happens because index 4 does not exist in the array. 
5. What is the difference between displaying an array using a for loop, a foreach loop, and 
Arrays.toString() in step 5? When should each one be used? 
  Answer: The for loop uses an index to access each array element, so it is useful when we need to 
  know the position of an element. The foreach loop directly reads each element without 
  using an index, so it is simpler when we only need to display or process all elements. 
  Meanwhile, Arrays.toString() displays the entire array in one line with square brackets and 
  commas. We can use the for loop when we need indexes, foreach when we need to access 
  every element, and Arrays.toString() when we want to print the whole array quickly.

----
### 3.2. Experiment 2: SIAKAD Case Study — Entering Student Scores and Pass/Fail Status
Experiment Duration: 45 minutes
In the Academic Information System (SIAKAD), lecturers need to enter students' final scores and quickly
determine the pass/fail status of each student.
1. Open VS Code. Create a new file and save it with the name ScoreArray<RollNumber>.java
2. Create the basic Java structure (the class and the main method), then import the Scanner library.
3. Declare an integer array named finalScores with a capacity of 10 elements:
4. Create a loop structure to receive input and fill the elements of the finalScores array:
5. Using a loop structure, display all of the elements of the finalScores array along with each student's
pass/fail status (PASS if the score is greater than 70, FAIL otherwise):
``` java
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
```
#### Output:
    Enter score for student 1: 67
    Enter score for student 2: 63
    Enter score for student 3: 13
    Enter score for student 4: 52
    Enter score for student 5: 632
    Enter score for student 6: 23
    Enter score for student 7: 62
    Enter score for student 8: 95
    Enter score for student 9: 625
    Enter score for student 10: 52
    Student 1: 67 - Fail
    Student 2: 63 - Fail
    Student 3: 13 - Fail
    Student 4: 52 - Fail
    Student 5: 632 - Pass
    Student 6: 23 - Fail
    Student 7: 62 - Fail
    Student 8: 95 - Pass
    Student 9: 625 - Pass
    Student 10: 52 - Fail

#### Questions and Answers:
1. What does i < finalScores.length mean? 
Ans: The condition i < finalScores.length means that the loop will continue as long as the 
value of i is smaller than the length of the array. Since finalScores has 10 elements, the loop 
will run 10 times, starting from index 0 until index 9. This prevents the program from 
accessing an index outside the array. 

2. Modify the program so that it displays only the scores of students who passed (score > 
70), without displaying those who failed. Explain the flow of the program!  
Ans: The program checks each student's score using the if condition. If the score is greater 
than 70, the program displays the student's number and score with the status "Pass". If the 
score is 70 or below, the program skips that student and does not display anything.

3. Change the loops in steps 4 and 5 from for loops to foreach loops. Can all parts of the 
program be converted to foreach? Explain which parts can and cannot be converted, along 
with the reasons.  
Ans: Yes, both loops can be converted into foreach loops, but there are some limitations. 
The first loop can use a foreach loop to enter scores, but we need another variable to track 
the student's number because foreach does not provide an index. The second loop can also 
use foreach to check and display each student's score. However, foreach is not suitable when 
we need to access or change array elements using their indexes. 

4. Modify the program so that it also calculates and displays the number of students who 
passed and the number of students who failed at the end of the program. 
Ans: First, the program asks the user to enter scores for 10 students and stores them in the 
array. Then, it checks each score. If the score is greater than 70, the pass variable increases 
by 1. Otherwise, the fail variable increases by 1. Finally, the program displays each student's 
result and the total number of students who passed and failed.

----

#### 3.3. Experiment 3: Arithmetic Operations on Arrays — Total, Average, Highest and Lowest
This experiment continues the SIAKAD case study to produce a summary of student scores, as commonly
shown in an end-of-semester score recap.
1. Open VS Code. Create a new file and save it with the name AverageScoreArray<RollNumber>.java
2. Create the basic Java structure, then import and declare Scanner for user input.
3. Create an integer array named studentScores with a capacity of 10, and declare the variables total
and average:
4. Fill the studentScores array with values entered by the user, and accumulate the total in the same
loop:
5. Calculate the average by dividing the total by the number of elements in the studentScores array:
6. As an enrichment exercise, also find the highest and lowest values in the studentScores array using a
for loop and comparison variables:

##### Programm:

``` java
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
```
#### Out put:
    Enter the score of Student # 1: 62
    Enter the score of Student # 2: 53
    Enter the score of Student # 3: 85
    Enter the score of Student # 4: 62
    Enter the score of Student # 5: 53
    Enter the score of Student # 6: 56  
    Enter the score of Student # 7: 96 
    Enter the score of Student # 8: 86
    Enter the score of Student # 9: 98
    Enter the score of Student # 10: 75
    The average score of the students is: 72.6
    TOotal Score: 726
    Highest score: 98
    Lowest score: 53

#### Questions and Answers:
1. Modify the code above so that it displays the number of students who passed, that is, 
students whose score is greater than 70 (> 70). 
Ans: To display the number of students who passed, we need to add an integer variable 
called passed and initialize it to 0. Inside the first loop, we use an if statement to check 
whether each student's score is greater than 70. If the condition is true, the passed variable 
increases by 1 using passed++. Finally, we display the total number of students who passed.
2. Modify the program above so that it accepts the number of array elements from user 
input (not always 10), while still calculating the total, average, highest value, and lowest 
value correctly.  
Ans: To allow the user to enter the number of students, we need to ask for the number of 
students using Scanner and store it in the numberOfStudents variable. Then, we use new 
int[numberOfStudents] to create an array based on the user's input instead of always 
creating an array with 10 elements. The program can still calculate the total, average, highest 
score, and lowest score using the same loops and conditions. This makes the program more 
flexible because the user can decide how many student scores to enter. 
3. Why is (double) total / studentScores.length used in the average calculation instead of 
simply total / studentScores.length? Explain! 
Ans: (double) total / studentScores.length is used because Java performs integer division 
when both values are integers. Integer division removes the decimal part of the result. By 
using (double), the total is converted into a decimal number before division, allowing Java to 
calculate the average more accurately, including decimal values. For example, 250 divided by 
3 gives 83.333 instead of just 83.
----
#### 3.4. Experiment 4: Simple Searching and Sorting
This experiment applies simple searching and sorting algorithms to student score data — two fundamental
skills that are widely used in real-world data processing.
 ##### Part A — Linear Search
1. Open VS Code. Create a new file and save it with the name ScoreSearch<RollNumber>.java
2. Create an array named scores that contains student score data, then specify a value (key) to search
for:

``` Java
package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class ScoreSearch {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int[] scores = {78, 65, 90, 55, 88, 72};
        int key = 90;
        boolean found = false;
        for (int i = 0; i < scores.length; i++) {
        if (scores[i] == key) {
        System.out.println("Score " + key + " was found at index " + i);
        found = true;
        break;
         }
        }
        if (!found) {
        System.out.println("Score " + key + " was not found.");
        }
    }  
}
```
#### OutPut:
    Score 90 was found at index 2

##### Part B — Bubble Sort
1. In VS Code, create a new file and save it with the name ScoreSort<RollNumber>.java
2. Use the same scores array as in Part A, then sort it from the smallest to the largest value using the
bubble sort algorithm:
``` java
package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class ScoreShort_24{
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};
        for (int i = 0; i < scores.length - 1; i++) {
             for (int j = 0; j < scores.length - 1 - i; j++) {
                if (scores[j] > scores[j + 1]) {
                    int temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
        }   
    System.out.println(Arrays.toString(scores));

    }
    
}
```
##### Output:
[55, 65, 72, 78, 88, 90]

##### Questions and Answers:
1. Explain the meaning of the break; statement in the Part A code above! 
Ans: The break; statement is used to stop the loop immediately when the searched value is 
found. It prevents the program from checking the remaining elements because the required 
value has already been located. 

2.2. Modify the Part A code so that the program accepts, as user input, the number of elements in the
scores array, the array contents, and a value (key) to search for, and then prints the index position of
that value (key) in the array.

``` java 
