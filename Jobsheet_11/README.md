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
 