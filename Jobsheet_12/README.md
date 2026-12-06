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


