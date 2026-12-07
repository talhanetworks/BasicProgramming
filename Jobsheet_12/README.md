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
package assignment_02;
import java.util.Scanner;
import java.util.ArrayList;
public class Caffe_24 {
    public static void Menu (String customerName, boolean isMember) {
        Scanner input = new Scanner (System.in);
        System.out.println("Welcome, " + customerName + "!");
        if (isMember){
            System.out.println("You are a member, you will get a discount of 10% on every purchase.");
        }
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }
    public static void main(String[] args) {
        Menu("John", true);
    }
    
}
```
##### OutPut:
    Welcome, John!
    You are a member, you will get a discount of 10% on every purchase.
    ===== CAFE RESTAURANT MENU =====
    1. Black Coffee - Rp 15,000
    2. Cappuccino - Rp 20,000
    3. Latte - Rp 22,000
    4. Teh Tarik - Rp 12,000
    5. Toast - Rp 10,000
    6. Fried Noodles - Rp 18,000
    ================================
    Please choose the menu you would like.

##### Questions:
1. What is the purpose of parameters in a function? Explain by referring to the 
parameters customerName and isMember of the Menu() function: how do the values passed from main affect the output? Compare the results of Menu("Andi",
true) and Menu("Budi", false) in step 4.
2. Explain the difference between a parameter and an argument by pointing directly at
the declaration Menu(String customerName, boolean isMember) and the call
Menu("Andi", true).
3. Try the following two calls one at a time: Menu() and Menu(true, "Andi"). Write
down the error message that appears for each call. Based on these two errors, what
rules must arguments follow when calling a function?
4. Modify the program as follows:
a. Add a parameter visitHour (int) to the Menu() function. If visitHour is between
14 and 16, display the message "Happy Hour! 20% discount on all drinks".
b. Change the main function so that the customer name, member status (y/n), and
visit hour are read from the keyboard using Scanner, then passed as arguments to
Menu().
c. Test the program for a customer named "Budi" who is a member and arrives at
15:00.
5. Look at the following code snippet. Write down the output it produces, then explain
why changing the value of name inside the changeName() function does not affect the
variable name in the main function. Based on this result, is a parameter the same as a
variable in main? Explain.
1 public static void changeName(String name) {
2 name = "Guest";
3 System.out.println("Inside the function: " + name);
4 }
5
6 public static void main(String[] args) {
7 String name = "Andi";
8 changeName(name);
9 System.out.println("In main: " + name);
10 }

##### Answers:
1. Parameters let a function receive input so it can behave differently each time without changing its code. customerName changes the greeting, and isMember decides whether the 10% discount message appears.

	* Menu("Andi", true) → "Welcome, Andi!" + member discount message + menu.
	* Menu("Budi", false) → "Welcome, Budi!" + menu only (no discount message).
2. 	Parameter VS argument.
    * Parameter: the variable in the declaration → String customerName, boolean isMember.
	* Argument: the actual value passed in the call → "Andi", true.
3. 	Wrong Call.
    * Menu() → error: method Menu in class ... cannot be applied to given types; required: String,boolean; found: no arguments (actual and formal argument lists differ in length).
	* Menu(true, "Andi") → error: incompatible types: boolean cannot be converted to String (and String to boolean).
4. Modified Program:
``` java
package assignment_02;
import java.util.Scanner;
import java.util.ArrayList;
public class Caffe_24 {
    public static void Menu (String customerName, boolean isMember, int visitHours , int totalDiscount) {
        Scanner input = new Scanner (System.in);
        System.out.println("Welcome, " + customerName + "!");
        if (isMember){
            System.out.println("You are a member, you will get a discount of 10% on every purchase.");
        } 
        if (visitHours >= 14 && visitHours <= 16) {
            System.out.println("Happy hours! 20% Discount on all drinks.");
        }
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       // Menu("John", true, 15);
        System.out.print("Enter Customer Name: ");
        String customerName = input.nextLine();
        System.out.print("Are you a member? (y/n): ");
        String isMemberResponse = input.nextLine();
        boolean isMember = isMemberResponse.equalsIgnoreCase("y");
        System.out.print("Enter Visit Hours: ");
        int visitHours = input.nextInt();
        //int totalDiscount = 0;
        int totalDiscount = 0;
        if (isMember) {
            totalDiscount += 10;
        }
        if (visitHours >= 14 && visitHours <= 16) {
            totalDiscount += 20;
        }

        Menu(customerName, isMember, visitHours, totalDiscount);
        System.out.println("Total Discount: " + totalDiscount + "%");
    }
    
}
```
##### OutPut:
    Enter Customer Name: Talha
    Are you a member? (y/n): y
    Enter Visit Hours: 16
    Welcome, Talha!
    You are a member, you will get a discount of 10% on every purchase.
    Happy hours! 20% Discount on all drinks.
    ===== CAFE RESTAURANT MENU =====
    1. Black Coffee - Rp 15,000
    2. Cappuccino - Rp 20,000
    3. Latte - Rp 22,000
    4. Teh Tarik - Rp 12,000
    5. Toast - Rp 10,000
    6. Fried Noodles - Rp 18,000
    ================================
    Please choose the menu you would like.
    Total Discount: 30%

5. Inside the function: Guest
In main: Andi
-----
##### 
##### Program:
``` java
package assignment_03;

import java.util.Scanner;

public class Caffe_24 {
    public static int calculateTotalPrice_24(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }
    public static void Menu(String customerName, boolean isMember, int visitHours, int totalDiscount) {
        System.out.println("Welcome, " + customerName + "!");
        if (isMember) {
            System.out.println("You are a member, you will get a discount of 10% on every purchase.");
        }
        if (visitHours >= 14 && visitHours <= 16) {
            System.out.println("Happy hours! 20% Discount on all drinks.");
        }
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String customerName = "John";
        boolean isMember = true;
        int visitHours = 15;

        Menu(customerName, isMember, visitHours, 30);

        System.out.print("Enter the menu number you want to order: ");
        int menuChoice = input.nextInt();
        System.out.print("Enter the quantity you want to order: ");
        int itemCount = input.nextInt();

        if (menuChoice < 1 || menuChoice > 6) {
            System.out.println("Invalid menu number! Please choose 1 to 6.");
        } else if (itemCount < 1) {
            System.out.println("Invalid quantity! It must be at least 1.");
        } else {
            int totalPrice = calculateTotalPrice_24(menuChoice, itemCount);
            int discountPercent = 0;
            if (isMember) {
                discountPercent += 10;
            }
            if (visitHours >= 14 && visitHours <= 16 && menuChoice <= 4) {
                discountPercent += 20;
            }

            int discountAmount = totalPrice * discountPercent / 100;
            int finalPrice = totalPrice - discountAmount;

            System.out.println("Total Price: Rp " + totalPrice);
            System.out.println("Discount (" + discountPercent + "%): Rp " + discountAmount);
            System.out.println("Final Price: Rp " + finalPrice);
        }

        input.close();
    }
}
```
##### OutPut:
    Welcome, John!
    You are a member, you will get a discount of 10% on every purchase.
    Happy hours! 20% Discount on all drinks.
    ===== CAFE RESTAURANT MENU =====
    1. Black Coffee - Rp 15,000
    2. Cappuccino - Rp 20,000
    3. Latte - Rp 22,000
    4. Teh Tarik - Rp 12,000
    5. Toast - Rp 10,000
    6. Fried Noodles - Rp 18,000
        ================================
    Please choose the menu you would like.
    Enter the menu number you want to order: 1
    Enter the quantity you want to order: 4
    Total Price: Rp 60000
    Discount (30%): Rp 18000
    Final Price: Rp 42000

###### Questions:
1. State the return type and the parameters of the function
calculateTotalPriceAttendanceNo, and explain what each parameter means in the
context of the cafe program. Compare it with the Menu() function, which is of type
void. When does a function need a return value, and when does it not?
2. Do the following two experiments, then compare the results:
a. Call calculateTotalPriceAttendanceNo without storing its return value in the
variable totalPayment.
b. Delete the line return totalPrice; and then compile.
Which one causes an error and which one does not? What can you conclude about
the rules for using return?
3. Run the program and enter menu number 7, then 0. What error appears and what
causes it? Next, modify the program so that:
a. the user can order more than one type of menu item (for example, menu items 1
and 3 at once) and the program displays the grand total of the order;
b. menu numbers outside the range 1 to 6 are rejected with the message "Menu not
available".
4. Create a new function calculateDiscount(int total, String promoCode,
boolean isMember) that returns the discount amount. 
a. If promoCode is "DISCOUNT50", the discount is 50%. If it is "DISCOUNT30", the
discount is 30%. Otherwise, display "Invalid promo code" and apply no promo
code discount.
b. Member customers get an additional 10% discount.
c. The main function displays the total price, the discount amount, and the total to
be paid.
(Hint: pay attention to the order of multiplication and division operations on the
int type so that the discount result is not truncated.)

###### Answewrs:
1. The function calculateTotalPriceAttendanceNo has the return type int, and its parameters are menuChoice (int) and itemCount (int). menuChoice is the menu number the customer picks (1 to 6), and itemCount is how many portions they order. Menu() is void because it only prints the menu and gives nothing back. A function needs a return value when the caller needs a result to use later (like the total price). It does not need one when it only performs an action such as printing.
2. (a) Calling the function without storing the return value does NOT cause an error. The program runs, but the result is simply thrown away. (b) Deleting return totalPrice; DOES cause a compile error ("missing return statement"), because an int function must return an int. Conclusion: a function with a non-void return type must always return a value, but the caller is free to ignore it.

3. Entering menu number 7 or 0 causes an ArrayIndexOutOfBoundsException. This happens because the array has only 6 items (index 0 to 5), and the code uses menuChoice - 1, giving index 6 or -1, which do not exist.
 ``` java
 public class CafeAttendanceNo {

    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");
        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static int calculateTotalPriceAttendanceNo(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};
        return itemPrices[menuChoice - 1] * itemCount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        int grandTotal = 0;
        while (true) {
            System.out.print("\nEnter menu number (0 to finish): ");
            int menuChoice = sc.nextInt();

            if (menuChoice == 0) {
                break;
            }
            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
                continue;
            }

            System.out.print("Enter the number of items: ");
            int itemCount = sc.nextInt();

            grandTotal += calculateTotalPriceAttendanceNo(menuChoice, itemCount);
        }

        System.out.println("Grand total of your order: Rp" + grandTotal);
        sc.close();
    }
} 
``` 
###### OUTPUT:
    Welcome, Andi!
    You are a member, enjoy 10% off every purchase!
    ===== CAFE RESTAURANT MENU =====
    1. Black Coffee - Rp 15,000
    2. Cappuccino - Rp 20,000
    3. Latte - Rp 22,000
    4. Teh Tarik - Rp 12,000
    5. Toast - Rp 10,000
    6. Fried Noodles - Rp 18,000
    ================================
    Please choose the menu you would like.

    Enter menu number (0 to finish): 3
    Enter the number of items: 2

    Enter menu number (0 to finish): 3
    Enter the number of items: 2

    Enter menu number (0 to finish): 3
    Enter the number of items: 2

    Enter menu number (0 to finish): 0
    Grand total of your order: Rp132000

4. Program Modified:
``` java
package assignment_03;
import java.util.Scanner;
import java.util.ArrayList;
public class CafeAttendanceNo {

    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");
        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static int calculateTotalPriceAttendanceNo(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};
        return itemPrices[menuChoice - 1] * itemCount;
    }

    public static int calculateDiscount(int total, String promoCode, boolean isMember) {
        int discount = 0;
        if (promoCode.equals("DISCOUNT50")) {
            discount += total * 50 / 100;
        } else if (promoCode.equals("DISCOUNT30")) {
            discount += total * 30 / 100;
        } else {
            System.out.println("Invalid promo code");
        }

        // Additional 10% for members
        if (isMember) {
            discount += total * 10 / 100;
        }

        return discount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();

        System.out.print("Are you a member? (y/n): ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y");

        Menu(customerName, isMember);

        int grandTotal = 0;
        while (true) {
            System.out.print("\nEnter menu number (0 to finish): ");
            int menuChoice = sc.nextInt();

            if (menuChoice == 0) {
                break;
            }
            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
                continue;
            }

            System.out.print("Enter the number of items: ");
            int itemCount = sc.nextInt();

            grandTotal += calculateTotalPriceAttendanceNo(menuChoice, itemCount);
        }

        sc.nextLine();
        System.out.print("Enter promo code (DISCOUNT50 / DISCOUNT30): ");
        String promoCode = sc.nextLine();

        int discount = calculateDiscount(grandTotal, promoCode, isMember);
        int totalToPay = grandTotal - discount;

        System.out.println("\n========== PAYMENT SUMMARY ==========");
        System.out.println("Total price  : Rp" + grandTotal);
        System.out.println("Discount     : Rp" + discount);
        System.out.println("Total to pay : Rp" + totalToPay);
        System.out.println("=====================================");

        sc.close();
    }
}
```
###### opUTPUT:
    Enter customer name: Muhammad Talha
    Are you a member? (y/n): y
    Welcome, Muhammad Talha!
    You are a member, enjoy 10% off every purchase!
    ===== CAFE RESTAURANT MENU =====
    1. Black Coffee - Rp 15,000
    2. Cappuccino - Rp 20,000
    3. Latte - Rp 22,000
    4. Teh Tarik - Rp 12,000
    5. Toast - Rp 10,000
    6. Fried Noodles - Rp 18,000
    ================================
    Please choose the menu you would like.

    Enter menu number (0 to finish): 2
    Enter the number of items: 1

    Enter menu number (0 to finish): 3
    Enter the number of items: 2

    Enter menu number (0 to finish): 4
    Enter the number of items: 1

    Enter menu number (0 to finish): 2
    Enter the number of items: 1

    Enter menu number (0 to finish): 0
    Enter promo code (DISCOUNT50 / DISCOUNT30): DISCOUNT50

    ========== PAYMENT SUMMARY ==========
    Total price  : Rp96000
    Discount     : Rp57600
    Total to pay : Rp38400
    =====================================

----
### 2.4 Experiment 4: Varargs Functions
1. Create a new class and save the file as CafeVisitorsAttendanceNo.java.
2. Create a function listVisitors (of type void) inside the class using a varargs parameter
3. Create a main function inside the class, and execute the listVisitors function from
inside the main function.
4. Run the program and observe the result
5. Add the following two lines to the main function, below the code in step 3 above:

##### Program:
``` java
package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class CafeVisitors_24 {
    static void listvisitores (String ... visitorNames) {
        System.out.println("Visitor Name:");
        for (int i = 0; i < visitorNames.length; i++) {
            System.out.println("- " + visitorNames[i]);
        }
    }
    public static void main (String[] args){
        listvisitores("John", "Alice", "Bob", "Eve");
        //listvisitores("Charlie");
        //listvisitores("Frank", "Grace", "Hannah", "Ivy", "Jack");
        
    }
    
}
```
##### OutPut:
    Visitor Name:
    - John
    - Alice
    - Bob
    - Eve

##### Questions:
##### Answers:
1. The three dots ... are called varargs (variable arguments). They mean the function can accept any number of Strings: zero, one, two, or many.
	* No compile-time error
	* No run-time error
	* The program still runs
2. Modified forecah loop:
``` java
package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class CafeVisitors_24 {
    static void listvisitores (String ... visitorNames) {
        System.out.println("Visitor Name:");
        for (String name : visitorNames)
            System.out.println("- " + name);
        /*for (int i = 0; i < visitorNames.length; i++) {
            System.out.println("- " + visitorNames[i]);
        }*/
    }
    public static void main (String[] args){
        listvisitores("John", "Alice", "Bob", "Eve");
        //listvisitores("Charlie");
        //listvisitores("Frank", "Grace", "Hannah", "Ivy", "Jack");
        
    }
    
}
```
3. Add the Table nO:
``` java
package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class CafeVisitors_24 {
    static void listvisitores (int tableNO, String ... visitorNames) {
        System.out.println("Table No: " + tableNO);
        System.out.println("Visitor Name:");
        for (String name : visitorNames)
            System.out.println("- " + name);
        /*for (int i = 0; i < visitorNames.length; i++) {
            System.out.println("- " + visitorNames[i]);
        }*/
    }
    public static void main (String[] args){
        listvisitores(5, "John", "Alice", "Bob", "Eve");
        //listvisitores(2, "Charlie");
        //listvisitores(3, "Frank", "Grace", "Hannah", "Ivy", "Jack");
        
    }
    
}
```
###### 0utput:
    Table No: 5
    Visitor Name:
    - John
    - Alice
    - Bob
    - Eve

Two rules for varargs in Java:

	1. A varargs parameter must always be the last parameter in the method's parameter list.
	2. A method can have only one varargs parameter.

4. make a neew mathold for the clerification:
``` java
package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class CafeVisitors_24 {
    static int calculateTotalPurchase(int... prices){
        int total = 0;
        for ( int price: prices){
            total += price;
        }
        return total;
    }
    static void listvisitores (int tableNO, String ... visitorNames) {
        System.out.println("Table No: " + tableNO);
        System.out.println("Visitor Name:");
        for (String name : visitorNames)
            System.out.println("- " + name);
        /*for (int i = 0; i < visitorNames.length; i++) {
            System.out.println("- " + visitorNames[i]);
        }*/
    }
    public static void main (String[] args){
        int total1= calculateTotalPurchase (15000);
        System.out.println("Total Purchase 1: " + total1);
        int total3= calculateTotalPurchase (10000, 20000, 30000);
        System.out.println("Total Purchase 2: " + total3);
        int total5= calculateTotalPurchase (5000, 10000, 15000, 20000, 25000);
        System.out.println("Total Purchase 3: " + total5);
        
        
        System.out.println();
        listvisitores(5, "John", "Alice", "Bob", "Eve");
        //listvisitores(2, "Charlie");
        //listvisitores(3, "Frank", "Grace", "Hannah", "Ivy", "Jack");
        
    }
    
}

```
##### Out Put:
    Total Purchase 1: 15000
    Total Purchase 2: 60000
    Total Purchase 3: 75000

    Table No: 5
    Visitor Name:
    - John
    - Alice
    - Bob
    - Eve
---
### 2.5 Experiment 5: Writing Programs with Functions versus Without Functions
1. Create a new class and save the file as CuboidCalculatorAttendanceNo.java.
2. Create a program to calculate the area of a rectangle and the volume of a cuboid
without using functions.
3. If the program above, which calculates the area of a rectangle and the volume of a
cuboid, is written with functions, it has three functions, namely calculateArea,
calculateVolume, and the main function, as shown below:
###### Program:
``` java
package assignment_05;
import java.util.Scanner;
import java.util.Arrays;
public class CuboidCalculator_24 {

    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        int length, width , height, area, volume;

        System.out.print("Enter the Length: ");
        length = input.nextInt();
        System.out.print("Enter the Width: ");
        width = input.nextInt();
        System.out.print("Enter the Height: ");
        height = input.nextInt();

        area = calculateArea(length, width);
        System.out.println("The Area of the Cuboid is: " + area);
        
        volume = calculateVolume(length, width, height);
        System.out.println("The Volume of the Cuboid is: " + volume);

    }
    static int calculateArea(int length, int width){
        int area = length * width;
        return area;
    }
    static int calculateVolume( int lenght , int width, int height){
        int volume = lenght * width * height;
        return volume;
    }
    
}
```
##### Output:
    Enter the Length: 12
    Enter the Width: 32
    Enter the Height: 43
    The Area of the Cuboid is: 384
    The Volume of the Cuboid is: 16512
##### Questions: 
1. Run the program CuboidCalculatorAttendanceNo in both the version without
functions and the version with functions, using the input length = 4, width = 3, and
height = 5. Is the output the same? Describe the execution order in the version with
functions, from the moment the program starts until the area of the rectangle and the
volume of the cuboid are displayed, including when the calculateArea function is
called from inside calculateVolume.
2. Look at the following program. Without running it, write down the output of the
program, then run it to check your answer. Explain the order of function calls that
occurs on lines 18 to 21.
3. The calculateVolume function is declared with the parameter order (int height,
int a, int b) and called with calculateVolume(height, length, width).
If the call is changed to calculateVolume(length, width, height), is the
result different? Why? Give one other example of a function whose result becomes
wrong if the order of its arguments is swapped. Can the compiler detect such a
mistake? Compare it with the call Menu(true, "Andi") in Experiment 2.
4. Add the function calculateCuboidSurfaceArea(int length, int width,
int height) that makes use of the calculateArea function. Then use the program to
calculate the surface area and volume of 3 cuboids of different sizes. Compare it with
doing the same thing in the version without functions: which version has more concise
code and is easier to fix if a formula is wrong? Explain why.

##### Answers:
1. The area of the rectangle is 12
The volume of the cuboid is 60

Execution order (version with functions):

	1. Program starts in main.
	2. Reads length = 4, width = 3, height = 5.
	3. Calls calculateArea(4, 3) returns 12, prints area.
	4. Calls calculateVolume(5, 4, 3).
	5. Inside calculateVolume, it calls calculateArea(4, 3) again returns 12.
	6. Then 12 × 5 = 60, returned to main and printed.

2. OUt put will be 
    8 6 4 2 
    3 1

3. Is the result different? Yes.

Original call: calculateVolume(height, length, width) means height = 5, a = 4, b = 3, so the result is 4 × 3 × 5 = 60 (correct).

Changed call: calculateVolume(length, width, height) means height = 4, a = 3, b = 5, so the result is 3 × 5 × 4 = 60. For a cuboid, multiplication is commutative, so the number happens to stay the same.

Why it is risky: arguments are matched by position, not by name. If the formula were not symmetric, the answer would be wrong.

Another example (order matters):

    static int subtract(int a, int b) {
    return a - b;
    }

    subtract(10, 3) = 7, but subtract(3, 10) = -7.

Can the compiler detect it? Not here, because all parameters are int, so any order compiles. In Experiment 2, Menu(true, "Andi") gives a compile error because the types (boolean, String) don't match (String, boolean). The compiler only catches wrong order when the types are different.

4. Modify the program:
``` java
package assignment_05;
import java.util.Scanner;
import java.util.Arrays;
public class CuboidCalculator_24 {

    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        int length, width , height, area, volume;

        System.out.print("Enter the Length: ");
        length = input.nextInt();
        System.out.print("Enter the Width: ");
        width = input.nextInt();
        System.out.print("Enter the Height: ");
        height = input.nextInt();

        area = calculateArea(length, width);
        System.out.println("The Area of the Cuboid is: " + area);

        volume = calculateVolume(length, width, height);
        System.out.println("The Volume of the Cuboid is: " + volume);


        System.out.println("Surface 1: " + calculateCuboidSurfaceArea(4, 3, 5));
        System.out.println("Volume 1: " + calculateVolume(5, 4, 3));

        System.out.println("Surface 2: " + calculateCuboidSurfaceArea(2, 2, 2));
        System.out.println("Volume 2: " + calculateVolume(2, 2, 2));

        System.out.println("Surface 3: " + calculateCuboidSurfaceArea(6, 4, 3));
        System.out.println("Volume 3: " + calculateVolume(3, 6, 4));

    }
    static int calculateArea(int length, int width){
        int area = length * width;
        return area;
    }
    static int calculateVolume( int lenght , int width, int height){
        int volume = lenght * width * height;
        return volume;
    }
    static int calculateCuboidSurfaceArea(int length, int width, int height){
        
        int base = calculateArea(length, width);
        int front = calculateArea(length, height);
        int side = calculateArea(width, height);
         return 2 * (base + front + side);
        }
}
```
##### OutPut:
    Enter the Length: 3
    Enter the Width: 4
    Enter the Height: 5
    The Area of the Cuboid is: 12
    The Volume of the Cuboid is: 60
    Surface 1: 94
    Volume 1: 60
    Surface 2: 24
    Volume 2: 8
    Surface 3: 108
    Volume 3: 72
----

#### Assignment # 03 Self Based
###### 1. Create a solid geometry program according to your attendance number. In each
variant, at least one function must call another function.
a. Odd attendance numbers: create a class CylinderConeAttendanceNo with the
following functions:
- circleArea(double r) which returns the area of a circle
- cylinderVolume(double r, double h) which calls the circleArea
function
- cylinderSurfaceArea(double r, double h)
- coneVolume(double r, double h) which calls the cylinderVolume
function and then divides the result by 3
b. Even attendance numbers: create a class CubePyramidAttendanceNo with the
following functions:
- squareArea(int s) which returns the area of a square
- cubeVolume(int s)
- cubeSurfaceArea(int s) which calls the squareArea function
- squarePyramidVolume(int s, int h) which calls the squareArea
function and returns a value of type double (volume = base area × height ÷
3). Make sure the division result is not truncated.
c. The main function repeatedly displays a menu of calculation options, reads the
required input, calls the appropriate function, and stops when the user chooses
0.

##### Prpgram:
``` java
package Assignment_06;
import java.util.Scanner;
import java.util.Arrays;
public class CylinderCone_24 {
    public static double circleArea(double r) {
        return Math.PI * r * r;
    }
    public static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }
    public static double cylinderSurfaceArea(double r, double h) {
        double baseAreas = 2 * circleArea(r);
        double sideArea = 2 * Math.PI * r * h;
        return baseAreas + sideArea;
    }
    public static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n=== CYLINDER & CONE CALCULATOR ===");
            System.out.println("1. Circle Area");
            System.out.println("2. Cylinder Volume");
            System.out.println("3. Cylinder Surface Area");
            System.out.println("4. Cone Volume");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("Program stopped. Goodbye!");
                break;
            }

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter radius (r): ");
                double r = sc.nextDouble();

                if (choice == 1) {
                    System.out.printf("Circle Area = %.2f\n", circleArea(r));
                } else {
                    System.out.print("Enter height (h): ");
                    double h = sc.nextDouble();

                    if (choice == 2) {
                        System.out.printf("Cylinder Volume = %.2f\n", cylinderVolume(r, h));
                    } else if (choice == 3) {
                        System.out.printf("Cylinder Surface Area = %.2f\n", cylinderSurfaceArea(r, h));
                    } else if (choice == 4) {
                        System.out.printf("Cone Volume = %.2f\n", coneVolume(r, h));
                    }
                }
            } else {
                System.out.println("Invalid option. Please choose 0-4.");
            }
        }

        sc.close();
    }
}
```
##### OUtPut:
    === CYLINDER & CONE CALCULATOR ===
    1. Circle Area
    2. Cylinder Volume
    3. Cylinder Surface Area
    4. Cone Volume
    0. Exit
    Choose an option: 1
    Enter radius (r): 2 
    Circle Area = 12.57

    === CYLINDER & CONE CALCULATOR ===
    1. Circle Area
    2. Cylinder Volume
    3. Cylinder Surface Area
    4. Cone Volume
    0. Exit
    Choose an option: 2
    Enter radius (r): 12
    Enter height (h): 32
    Cylinder Volume = 14476.46

    === CYLINDER & CONE CALCULATOR ===
    1. Circle Area
    2. Cylinder Volume
    3. Cylinder Surface Area
    4. Cone Volume
    0. Exit
    Choose an option: 2
    Enter radius (r): 2
    Enter height (h): 12
    Cylinder Volume = 150.80

    === CYLINDER & CONE CALCULATOR ===
    1. Circle Area
    2. Cylinder Volume
    3. Cylinder Surface Area
    4. Cone Volume
    0. Exit
Choose an option: 0
Program stopped. Goodbye!

----
###### 2. A waste bank records the weight of waste deposits (kg) from N customers. 
Create a class WasteBankAttendanceNo that contains the following functions:
a. Function inputDeposits to:
- Receive the parameter n (the number of customers)
- Read the deposit weight of each customer from user input
- Return an array containing the deposit data (return type double[])
b. Function displayDeposits to:
- Receive a parameter in the form of a deposit array
- Display the deposit weight of each customer
c. Function totalDeposits to:
- Receive a parameter in the form of a deposit array
- Calculate and return the total deposit weight of all customers (return type
double)
d. Function calculateBalance to:
- Receive the parameters deposit weight (kg) and price per kg
- Return the balance in rupiah (return type double). Use a price of Rp3,000 per
kg and display the balance of each customer
e. Function topDepositor to:
- Receive a parameter in the form of a deposit array
- Return the index of the customer with the largest deposit (return type int)
f. Function main to:
- Read the value of N (the number of customers) from user input
- Call all of the functions above and display the results

##### Program:
``` java
package Assignment_06;
import java.util.Scanner;
import java.util.Arrays;
public class WasteBank_24 {
    public static double[] inputDeposits(int n) {
        Scanner sc = new Scanner(System.in);
        double[] deposits = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter deposit (kg) for customer " + (i + 1) + ": ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }
    public static void displayDeposits(double[] deposits) {
        System.out.println("\n--- Deposit List ---");
        for (int i = 0; i < deposits.length; i++) {
            System.out.println("Customer " + (i + 1) + ": " + deposits[i] + " kg");
        }
    }
    public static double totalDeposits(double[] deposits) {
        double total = 0;
        for (int i = 0; i < deposits.length; i++) {
            total = total + deposits[i];
        }
        return total;
    }
    public static double calculateBalance(double weight, double pricePerKg) {
        double balance = weight * pricePerKg;
        return balance;
    }
    public static int topDepositor(double[] deposits) {
        int maxIndex = 0;
        for (int i = 0; i < deposits.length; i++) {
            if (deposits[i] > deposits[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();
        double[] data = inputDeposits(n);
        displayDeposits(data);
        double total = totalDeposits(data);
        System.out.println("\nTotal Deposit: " + total + " kg");

        System.out.println("\n--- Customer Balances ---");
        for (int i = 0; i < data.length; i++) {
            double money = calculateBalance(data[i], 3000);
            System.out.println("Customer " + (i + 1) + ": Rp" + (long )money);
        }
        int highest = topDepositor(data);
        System.out.println("\nLargest Depositor: Customer " + (highest + 1) 
                           + " (" + data[highest] + " kg)");
    }
}
```
##### OutPut:
    Enter number of customers: 3
    Enter deposit (kg) for customer 1: 23400
    Enter deposit (kg) for customer 2: 22000
    Enter deposit (kg) for customer 3: 32000

    --- Deposit List ---
    Customer 1: 23400.0 kg
    Customer 2: 22000.0 kg
    Customer 3: 32000.0 kg

    Total Deposit: 77400.0 kg

    --- Customer Balances ---
    Customer 1: Rp70200000
    Customer 2: Rp66000000
    Customer 3: Rp96000000

    Largest Depositor: Customer 3 (32000.0 kg)

----
##### 3. Mr. Rudi runs a laundry business. Below is a summary of the laundry weight (kg) for 4
types of services over 6 days:
a. Create a class LaundrySummaryAttendanceNo that is used to store and process
the data above using a 2-dimensional array, as well as 1-dimensional arrays for
the service names and the price per kg. Inside the class, create and use the
following functions:
- A function to input the laundry weight data of every service for every day.
- A function to display all of the data in table form.
- The function totalPerService(int[][] data, int serviceIndex)
that returns the total laundry weight of one service over 6 days.
- A function to display the service with the highest total laundry weight (display
the service name and its total).
- The function busiestDay(int[][] data) that returns the index of the
day with the largest total laundry weight.
- A function to calculate and display the income of each service as well as the
total income over 6 days.
Use the main function to call all of the functions above and display the results.
b. Modify the program in 3 (a) so that the number of services and the number of
days are read from user input. For each service, the service name and the price
per kg are also read from user input, while the days are simply displayed as Day
1, Day 2, and so on. Adjust the array sizes and the calculation process so that the
program keeps working correctly.

#### Program:
``` java
package Assignment_06;
import java.util.Scanner;
import java.util.Arrays;
public class LundrySummary_24 {
    public static void inputData(int[][] data, String[] services, String[] days) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < services.length; i++) {
            System.out.println("\nEnter weight (kg) for " + services[i] + ":");
            for (int j = 0; j < days.length; j++) {
                System.out.print("  " + days[j] + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    public static void displayTable(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.println("\n==================== LAUNDRY SUMMARY TABLE ====================");
        System.out.print("Service\t\tPrice\t");
        for (int j = 0; j < days.length; j++) {
            System.out.print(days[j] + "\t");
        }
        System.out.println("\n---------------------------------------------------------------");

        for (int i = 0; i < services.length; i++) {
            System.out.print(services[i] + "\tRp" + prices[i] + "\t");
            for (int j = 0; j < days.length; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("===============================================================");
    }
    public static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total = total + data[serviceIndex][j];
        }
        return total;
    }
    public static void highestService(int[][] data, String[] services) {
        int maxWeight = 0;
        int maxIndex = 0;

        for (int i = 0; i < services.length; i++) {
            int total = totalPerService(data, i); // Reuse function #3
            if (total > maxWeight) {
                maxWeight = total;
                maxIndex = i;
            }
        }
        System.out.println("\nHighest Weight Service: " + services[maxIndex] + " (" + maxWeight + " kg)");
    }
    public static int busiestDay(int[][] data) {
        int maxDayWeight = 0;
        int bestDayIndex = 0;
        for (int j = 0; j < data[0].length; j++) {
            int dayTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dayTotal = dayTotal + data[i][j];
            }

            if (dayTotal > maxDayWeight) {
                maxDayWeight = dayTotal;
                bestDayIndex = j;
            }
        }
        return bestDayIndex;
    }
    public static void displayIncome(int[][] data, String[] services, int[] prices) {
        int totalIncome = 0;
        System.out.println("\n--- Income Summary ---");

        for (int i = 0; i < services.length; i++) {
            int weight = totalPerService(data, i); // Reuse function #3
            int income = weight * prices[i];
            totalIncome = totalIncome + income;

            System.out.println(services[i] + ": Rp" + income);
        }
        System.out.println("Total Income (6 days): Rp" + totalIncome);
    }
    public static void main(String[] args) {
        String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
        int[] prices = {6000, 8000, 5000, 12000};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

        int[][] laundryData = new int[4][6];
        inputData(laundryData, services, days);
        displayTable(laundryData, services, prices, days);
        highestService(laundryData, services);
        int busiestIndex = busiestDay(laundryData);
        System.out.println("Busiest Day: " + days[busiestIndex]);
        displayIncome(laundryData, services, prices);
    }
}
```
##### OutPut:
    Enter weight (kg) for Wash & Dry:
     Mon: 12
     Tue: 15
     Wed: 10
     Thu: 18
     Fri: 20
     Sat: 25

    Enter weight (kg) for Wash & Iron:
      Mon: 20
      Tue: 18
      Wed: 22
      Thu: 15
      Fri: 30
      Sat: 35

    Enter weight (kg) for Iron Only:
      Mon: 8
      Tue: 5
      Wed: 10
      Thu: 7
      Fri: 6
      Sat: 12

    Enter weight (kg) for Express:
      Mon: 3
      Tue: 6
      Wed: 2
      Thu: 5
      Fri: 8
      Sat: 10

    ==================== LAUNDRY SUMMARY TABLE ====================
    Service         Price   Mon     Tue     Wed     Thu     Fri     Sat
    ---------------------------------------------------------------
    Wash & Dry      Rp6000  12      15      10      18      20      25
    Wash & Iron     Rp8000  20      18      22      15      30      35
    Iron Only       Rp5000  8       5       10      7       6       12
    Express Rp12000 3       6       2       5       8       10
    ===============================================================

    Highest Weight Service: Wash & Iron (140 kg)
    Busiest Day: Sat

    --- Income Summary ---
    Wash & Dry: Rp600000
    Wash & Iron: Rp1120000
    Iron Only: Rp240000
    Express: Rp408000
    Total Income (6 days): Rp2368000

----
