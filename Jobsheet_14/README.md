# JobSheet 14 Week (16)
 ### Name: Muhammad Talha
 ### NIM : 264107020089
 ### CLass: TI-1I

 ---
 ## Objectives
● Students are able to understand the concept of recursive functions.
● Students are able to implement recursive functions in program code.

---
#### 2.1 Experiment 1: Factorial Function Using Recursion and Iteration
In this experiment, you will create a program that calculates the factorial of a number using a
recursive function. You will also create a function that calculates the factorial using an
iterative algorithm for comparison.
1. Create a new project named Recursion, then create a Java file named Experiment1
2. Create a static function named factorialRecursive(), with a return type of int and one
parameter of type int, which is the number whose factorial will be calculated.

###### Program:
``` java
package assignment_01;
import java.util.Scanner;
import java.util.Arrays;
public class recursive_24 {

    static int factorialRecursive (int n){
        if ( n == 0) {
            return 1;
        } else {
            return ( n* factorialRecursive(n-1));
        }
    }

    static int factorialIterative (int n){
        int factor = 1;
         for ( int i = n ; i >= 1 ; i --){
            factor = factor * i ;
         }
         return factor;

        }
    public static void main(String [] args){
        System.out.println(factorialIterative(5));
        System.out.println(factorialRecursive(5));
    }
    
}
```
###### OutPUt:
    120
    120

##### Questions:
1. What is a recursive function? Point out the Base Case and the Recursion Call in the
factorialRecursive() function, and explain the purpose of each.
2. Run the program with n = 0, 1, and 5. Compare the results of factorialRecursive() and
factorialIterative(). Explain the difference in the execution flow of the two functions.
3. Without running the program, write out the trace of the expansion phase and the
substitution phase for the call factorialRecursive(4). Then run the program to check your
result.
4. Change the Recursion Call from factorialRecursive(n-1) to factorialRecursive(n+1), then
run the program with n = 5. Explain why a StackOverflowError occurs, and fix the
program code.

##### Answers:
1.  recursive function is a function that calls itself to solve a smaller version of the same problem.

	* Base Case: if (n == 0) return 1;: it stops the recursion so it doesn't run forever.
	* Recursion Call: return n * factorialRecursive(n - 1);: it calls itself with a smaller number to move closer to the base case.
2.  
| n | Recursive | Iterative |
    |---|-----------|-----------|
    | 0 | 1         | 1         |
    | 1 | 1         | 1         |   
    | 5 | 120       | 120       |

Difference: Both give the same result.

   * Recursive: the function calls itself again and again until n = 0, then returns the values back.
   * Iterative: uses a for loop to multiply the numbers one by one, with no self-calling.

3. 
expansion phase:

4 * factorialRecursive(3)
3 * factorialRecursive(2)
2 * factorialRecursive(1)
1 * factorialRecursive(0)
return 1   (Base Case)

Subsititions Phase:

1 * 1 = 1
2 * 1 = 2
3 * 2 = 6
4 * 6 = 24

Result= 24. 

4. Why StackOverflowError happens: n goes 5 → 6 → 7 → 8 ... and never reaches 0 (the base case). So the function keeps calling itself forever until the memory (stack) is full.

---

##### 2.2 Experiment 2: Power Function Using Recursion
In this experiment, you will create a program that calculates the power of a number using a
recursive function.
1. In the project Recursion, create a Java file named Experiment2
2. Create a static function named calculatePower(), with a return type of int and two
parameters of type int: the number to be raised to a power and the exponent.
3. Create the main function and declare a Scanner named sc
4. Create two variables of type int named number and exponent
5. Add the following code to receive input from the keyboard
6. Call the calculatePower function that you created earlier by passing two parameter
values.

###### Programm:
``` java
package assignment_02;
import java.util.Scanner;
import java.util.Arrays;
public class Experiment2_24 {
    static int calculatePower ( int x , int y ){
        if ( y ==0 ){
            return 1;
        }
        return x * calculatePower(x, y - 1);
    }

    public static void main ( String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number to calculate: ");
        int number = sc.nextInt();
        System.out.print("Exponent: ");
        int exponent = sc.nextInt();
        System.out.println(calculatePower(number, exponent));
    }  

}
```
###### OutPut:
Number to calculate: 3
Exponent: 4
81

##### Questions:
1. In Experiment2, explain when the recursive calls of the calculatePower() function stop.
Point out the Base Case and the Recursion Call in this function.
2. Predict the results of the calls calculatePower(5,0) and calculatePower(0,5), then run
the program to check your answers. Explain the results.
3. Add program code to print the power calculation series. Example: calculatePower(2,5)
prints 2x2x2x2x2x1 = 32.
4. Create a function calculatePowerIterative() for comparison. Test both functions using
the same input and compare the results.

##### Answers:
1. They stop when y == 0
base case: if ( y==0) return 1;
Recurison call: return x* calculatePower (x, Y-1);

2. 	Predications: 
    * calculatePower(5,0) → 1 (any number to the power 0 is 1, base case hits right away)
    * calculatePower(0,5) → 0 (0 × 0 × 0 × 0 × 0 × 1 = 0)

3. Print the power serise:
``` java
package assignment_02;
import java.util.Scanner;
import java.util.Arrays;
public class Experiment2_24 {
    static int calculatePower ( int x , int y ){
        if ( y ==0 ){
            System.out.print("1 = ");
            return 1;
        } else {
            System.out.print(x + "x");
        return x * calculatePower(x, y - 1);
        }
    }

    public static void main ( String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number to calculate: ");
        int number = sc.nextInt();
        System.out.print("Exponent: ");
        int exponent = sc.nextInt();
        System.out.println(calculatePower(number, exponent));
         int result = calculatePower(number, exponent);
         System.out.println(" " + result);
    }  

}
```
##### Out put:
Number to calculate: 3
Exponent: 4
3x3x3x3x1 =81
3x3x3x3x1 = 81

4.  IterativeVersion and comparison:
``` java
package assignment_02;
import java.util.Scanner;
import java.util.Arrays;
public class Experiment2_24 {
    static int calculatePower ( int x , int y ){
        if ( y ==0 ){
            System.out.print("1 = ");
            return 1;
        } else {
            System.out.print(x + "x");
        return x * calculatePower(x, y - 1);
        }
    }

    static int calculatePowerIterative(int x , int y ) {
        int result = 1;
        for ( int i =1; i <= y ; i++){
            result = result *x;
        }
        return result;

    }

    public static void main ( String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number to calculate: ");
        int number = sc.nextInt();
        System.out.print("Exponent: ");
        int exponent = sc.nextInt();
        System.out.println(calculatePower(number, exponent));
         int result = calculatePower(number, exponent);
         System.out.println(" " + result);

         System.out.println(calculatePowerIterative(number, exponent));
    }  

}
```
##### Output:
    Number to calculate: 3
    Exponent: 4
    3x3x3x3x1 = 81
    3x3x3x3x1 =  81
    81
----
###### 2.3 Experiment 3: Investment Balance Calculation Using Recursion

In this experiment, you will create a program that calculates the amount of money an investor
has after earning a profit on an investment for several years, using a recursive function.
1. In the project Recursion, create a Java file named Experiment3
2. Create a static function named calculateProfit(), with a return type of double and two
parameters: the investor balance of type double and the investment duration of type int.
In this case, the profit rate is assumed to be 11% per year. Since the profit is calculated
as profit * balance, the amount of money after the profit is added is balance + profit *
balance. Here, the profit is 0.11 * balance, and the balance is treated as 1 * balance, so
1 * balance + 0.11 * balance can be simplified to 1.11 * balance to calculate the balance
after the profit is added (in one year).
3. Create the main function and declare a Scanner named sc
4. Create a variable of type double named initialBalance and a variable of type int named
years
5. Add the following code to receive input from the keyboard
6. Call the calculateProfit function that you created earlier by passing two parameter values.

###### Program:
``` java
package assignment_03;
import java.util.Scanner;
import java.util.Arrays;
public class Experiment3_24 {
    static double calculateProfit( double balance, int years){
        if (years == 0){
            return balance;
        }else{
            return ( 1.11 * calculateProfit( balance, years - 1));
        }
    }
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Initaial Balance amount: ");
        int initalBalance = sc.nextInt();
        System.out.print("Invistment Durtation years: ");
        int InvistmentDuration = sc.nextInt();

        /*System.out.print("Balance after "+ InvistmentDuration + " years: ");
        System.out.printf(calculateProfit(initalBalance, InvistmentDuration)); 
        */
         System.out.printf("Balance after %d years: %.2f%n", InvistmentDuration, calculateProfit(initalBalance, InvistmentDuration));
    }
    
}
```
###### OutPut:
    Initaial Balance amount: 130000
    Invistment Durtation years: 4
    Balance after 4 years: 197349.15

###### Questions:
1. In Experiment3, point out the Base Case and the Recursion Call in the calculateProfit()
function, and explain the purpose of each.
2. Write out the trace of the expansion phase and the substitution phase for the call
calculateProfit(100000,3), then run the program to check the result.
3. Predict the results of the calls calculateProfit(100000,0) and calculateProfit(100000,1),
then verify them by running the program.
4. Modify the calculateProfit() function so that the profit percentage becomes an additional
parameter. Test the program with an initial balance of Rp100,000, profit percentages of
5% and 10%, and an investment duration of 3 years. Compare the results.

##### Answers:
1. 	Base case and resursion call:
   * Base Case: if (years == 0) return balance; → Stops when no years are left (balance stays the same).
	* Recursion Call: return 1.11 * calculateProfit(balance, years - 1); → Adds 11% profit for each year and moves closer to 0.
2. Expansion:
    calculateProfit(100000,3) = 1.11 * calculateProfit(100000,2)
    calculateProfit(100000,2) = 1.11 * calculateProfit(100000,1)
    calculateProfit(100000,1) = 1.11 * calculateProfit(100000,0)
    calculateProfit(100000,0) = 100000   (base case)

Subsitution:
    calculateProfit(100000,1) = 1.11 * 100000 = 111000
    calculateProfit(100000,2) = 1.11 * 111000 = 123210
    calculateProfit(100000,3) = 1.11 * 123210 = 136763.1

Result: 136763.1

3. 	Predictions:
    * calculateProfit(100000, 0) → 100000.0 (base case, no profit)
	* calculateProfit(100000, 1) → 111000.0 (1.11 × 100000)

4. Modified Funucation ( Profit% as parameter)

``` java 
package assignment_03;
import java.util.Scanner;
import java.util.Arrays;
public class Experiment3_24 {
    static double calculateProfit( double balance, int years , double rate){
        if (years == 0){
            return balance;
        }else{
          //  return ( 1.11 * calculateProfit( balance, years - 1));
          return ( 1 + rate / 100) * calculateProfit(balance, years - 1, rate);
        }
    }
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Initaial Balance amount: ");
        int initalBalance = sc.nextInt();
        System.out.print("Invistment Durtation years: ");
        int InvistmentDuration = sc.nextInt();
        int totalprofit =0;

        /*System.out.print("Balance after "+ InvistmentDuration + " years: ");
        System.out.printf(calculateProfit(initalBalance, InvistmentDuration)); 
        */
         System.out.printf("Balance after %d years: %.2f%n", InvistmentDuration, calculateProfit(initalBalance, InvistmentDuration , totalprofit));
         System.out.println("5%      : " + calculateProfit(100000, 3, 5));
         System.out.println("10%     : " + calculateProfit(100000, 3, 10));
    }
    
}
```
##### OutPut:
    Initaial Balance amount: 120000
    Invistment Durtation years: 3
    Balance after 3 years: 120000.00
    5%      : 115762.5
    10%    : 133100.0000000000

----

##### 1. Create a program that implements a recursive function and an iterative function to
calculate and print the total of N numbers according to the following rules:
▪ Odd attendance number: the sum of the first N odd numbers (1 + 3 + 5 + 7 + …).
▪ Even attendance number: the sum of the first N even numbers (2 + 4 + 6 + 8 + …).
Compare the calculation results of the two functions.
Example program output:
Odd Attendance Number: Even Attendance Number:

###### Program:
``` java
package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class SumNnumber_23 {

        static int sumRecursive( int n , int type){
            if ( n==0)  return 0;
            int value = ( type == 1) ? (2*n-1) : (2*n);
            return value + sumRecursive(n - 1, type);
        }
    
    static int sumIterative(int n, int type) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += (type == 1) ? (2 * i - 1) : (2 * i);
        }
        return total;
    }

    static String series(int n, int type) {
        String s = "";
        for (int i = 1; i <= n; i++) {
            int v = (type == 1) ? (2 * i - 1) : (2 * i);
            s += v + (i < n ? " + " : "");
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        System.out.print("Type (1 = Odd, 2 = Even): ");
        int type = sc.nextInt();

        System.out.println("Recursive:");
        System.out.println(series(n, type) + " = " + (sumRecursive(n, type)));
        System.out.println("Iterative:");
        System.out.println(series(n, type) + " = " + sumIterative(n, type));
    }

}
```
###### Output:
    Enter N: 5
    Type (1 = Odd, 2 = Even): 2
    Recursive:
    2 + 4 + 6 + 8 + 10 = 30
    Iterative:
    2 + 4 + 6 + 8 + 10 = 30

Odd:

    Enter N: 5
    Type (1 = Odd, 2 = Even): 1
    Recursive:
    1 + 3 + 5 + 7 + 9 = 25
    Iterative:
    1 + 3 + 5 + 7 + 9 = 25

----

##### 2. A store gives a tiered discount of 10% at each stage, applied to the item price after the
previous discount. Create a program that uses a recursive function to calculate the final
price of the item, with the initial price and the number of discount stages as input. Display
the item price at each discount stage along with the final price.
###### Program"
``` Java
package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class tieredDiscount_24 {
    static double discount(double price, int stages, int current) {
        if (current > stages) return price;
        price = price * 0.9; 
        System.out.printf("Price after discount stage %d: Rp%.2f%n", current, price);
        return discount(price, stages, current + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the initial price: ");
        double price = sc.nextDouble();
        System.out.print("Enter the number of discount stages: ");
        int stages = sc.nextInt();

        System.out.println();
        double finalPrice = discount(price, stages, 1);
        System.out.printf("Final price: Rp%.2f%n", finalPrice);
    }
    
}
```
###### Output:

    Enter the initial price: 123000
    Enter the number of discount stages: 3

    Price after discount stage 1: Rp110700.00
    Price after discount stage 2: Rp99630.00
    Price after discount stage 3: Rp89667.00
    Final price: Rp89667.00

-----