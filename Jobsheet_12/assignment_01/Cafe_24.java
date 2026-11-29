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
       

    // 1. No, a function without parameters does not always have to be of type void. A parameterless function can return a value. For example, in the context of the cafe program, we can create a function called menuCount() that returns the number of items on the menu.

        //2. When calling the Menu() function three times, we only need to write three lines of code. However, if we were to display the menu list three times by writing the statements directly in the main function, we would need to write 18 lines of code (6 lines for each menu display). The benefits of using functions include code reusability, improved readability, and easier maintenance. By encapsulating the menu display logic in a function, we can easily modify the menu in one place without having to change it in multiple locations throughout the code.

        //3. if i remove the void form the Menu() funcation, it will cause a compilation error because the function would be expected to return a value, but it does not have a return statement. The void keyword indicates that the function does not return any value. If we remove it, we need to specify a return type (e.g., int, String) and provide a return statement in the function body.

        //4. it will remain the same bcs the execution of a the program start form the main funcation.so it not depend on the order of the funcations declared at all about the order. 
}
