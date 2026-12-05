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
