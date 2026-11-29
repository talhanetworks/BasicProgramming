 # JobSheet 12 Week (13)
 #### Name: Muhammad Talha
 #### NIM : 264107020089
 #### CLass: TI-1I

 ---
 ## Objectives
 1. Students are able to understand how to use static functions in Java with parameters
and return values.
2. Students are able to write programs using static functions and execute those functions.
3. Students are able to use varargs parameters and compare programs written with and
without functions.
----
#### 2. Practical Work
2.1 Experiment 1: Creating a Function Without Parameters
Experiment Time: 30 minutes
1. Create a new package named Jobsheet12, then create a new class and save the file as
CafeAttendanceNo.java.
2. Create a Menu function inside the class. 
3. Create a main function inside the class, and execute the Menu function from inside
the main function.
##### Code:
``` java
package BasicProgramming.Jobsheet_12.assignment_01;
import java.util.Scanner;
public class Cafe_24 {
 public static void Menu (String custoomerName, boolean isMember) {

            System.out.println("Wellcome, " + custoomerName + "!");
            if (isMember){
                System.out.println("You are a member, you will get a discount of 10%.");
            }
        System.out.println("=== CAFE PESTAURANT MENU ===");
        System.out.println("1. Black Coffee -Rp 15,000");
        System.out.println("2. Cappuccino -Rp 20,000");
        System.out.println("3. Latte -Rp 25,000");
        System.out.println("4. Teh Tarik -Rp 10,000");
        System.out.println("5. Lemon Tea -Rp 12,000");
        System.out.println("6. Fried Noodles -Rp 18,000");
        System.out.println("================================");
        System.out.println("please choose the menu you would like.");
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Cafe_24 cafe = new Cafe_24();
        Menu("John", true);
        Menu("Alice", false);
        //Menu();
        //Menu();
    }
}   
```
#### Output:
    Wellcome, John!
    You are a member, you will get a discount of 10%.
    === CAFE PESTAURANT MENU ===
    1. Black Coffee -Rp 15,000
    2. Cappuccino -Rp 20,000
    3. Latte -Rp 25,000
    4. Teh Tarik -Rp 10,000
    5. Lemon Tea -Rp 12,000
    6. Fried Noodles -Rp 18,000
    ================================
    please choose the menu you would like.
    Wellcome, Alice!
    === CAFE PESTAURANT MENU ===
    1. Black Coffee -Rp 15,000
    2. Cappuccino -Rp 20,000
    3. Latte -Rp 25,000
    4. Teh Tarik -Rp 10,000
    5. Lemon Tea -Rp 12,000
    6. Fried Noodles -Rp 18,000
    ================================
    please choose the menu you would like.

#### Questions & Answers:
1. Does a function without parameters always have to be of type void? Explain, then
give one example of a parameterless function that returns a value in the context of
the cafe program (for example, menuCount() which returns the value 6).
2. Call the Menu() function three times inside the main function, then run the program.
Compare it with displaying the menu list three times by writing the statements directly
in main without a function: how many lines of code must be written in each approach?
What are the benefits of using functions?
3. Remove the static keyword from the Menu() function, then compile the program.
What error message appears? Explain why this error occurs.
4. Move the declaration of the Menu() function below the main function, then run the
program. Does the result change? Describe the execution flow of the program, from
the moment it starts until the menu list appears on the screen, then explain why the
order in which functions are written inside a class does not affect their execution
order.

##### Answers:
1. No, a function without parameters does not always have to be of type void. A parameterless function can return a value. For example, in the context of the cafe program, we can create a function called menuCount() that returns the number of items on the menu.

2. When calling the Menu() function three times, we only need to write three lines of code. However, if we were to display the menu list three times by writing the statements directly in the main function, we would need to write 18 lines of code (6 lines for each menu display). The benefits of using functions include code reusability, improved readability, and easier maintenance. By encapsulating the menu display logic in a function, we can easily modify the menu in one place without having to change it in multiple locations throughout the code.

3. if i remove the void form the Menu() funcation, it will cause a compilation error because the function would be expected to return a value, but it does not have a return statement. The void keyword indicates that the function does not return any value. If we remove it, we need to specify a return type (e.g., int, String) and provide a return statement in the function body.

4. it will remain the same bcs the execution of a the program start form the main funcation.so it not depend on the order of the funcations declared at all about the order. 

----
#### 2.2 Experiment 2: Creating a Function With Parameters
Experiment Time: 40 minutes
1. Reopen the class CafeAttendanceNo.java that you created in Experiment 1.
2. Modify the Menu function so that it has two parameters, of type String and boolean.
3. Execute the Menu() function from inside the main function.

#### COde:
``` java



