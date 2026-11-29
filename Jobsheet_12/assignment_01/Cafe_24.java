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