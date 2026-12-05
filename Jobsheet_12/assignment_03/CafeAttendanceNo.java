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







  /*  public static void Menu(String customerName, boolean isMember) {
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
} */







 /*public class Caffe_24 {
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
} */
