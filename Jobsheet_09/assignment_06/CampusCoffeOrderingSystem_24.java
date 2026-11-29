package assignment_06;
import java.util.Scanner;
import java.util.Arrays;
public class CampusCoffeOrderingSystem_24 {
     static String[] menu = {"Fried Rice", "Fried Noodles", "Toast", "French Fries",
                            "Pulled Tea", "Cappuccino", "Chocolate Ice"};
     static int[] prices = {15000, 13000, 10000, 12000, 8000, 18000, 20000};
 

     static int linearSearch(String name) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(name.trim())) {
                return i;
            }
        }
        return -1;
    }

    static void displayMenu() {
        System.out.println("========== CAFE MENU ==========");
        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%d. %-15s Rp %,d%n", (i + 1), menu[i], prices[i]);
        }
        System.out.println("===============================");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        displayMenu();

        System.out.print("\nSearch menu item: ");
        String searchName = input.nextLine();
        int found = linearSearch(searchName);

        if (found != -1) {
            System.out.printf("'%s' is available. Price: Rp %,d%n", menu[found], prices[found]);
        } else {
            System.out.println("Sorry, '" + searchName + "' is not available on the menu.");
        }

        int n;
        do {
            System.out.print("\nEnter the number of items to order: ");
            while (!input.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                input.next();
            }
            n = input.nextInt();
            if (n <= 0) {
                System.out.println("Number of items must be greater than 0.");
            }
        } while (n <= 0);
        input.nextLine(); // clear leftover newline

        String[] orders = new String[n]; // separate array for ordered items
        int[] orderPrices = new int[n];  // price for each ordered item
        int total = 0;

        for (int i = 0; i < n; i++) {
            while (true) {
                System.out.print("Enter menu name for item " + (i + 1) + ": ");
                String name = input.nextLine();
                int index = linearSearch(name); // validate against menu

                if (index != -1) {
                    orders[i] = menu[index];
                    orderPrices[i] = prices[index];
                    total += prices[index];
                    break;
                } else {
                    System.out.println("Menu item not found. Please try again.");
                }
            }
        }

        System.out.println("\n============== ORDER SUMMARY ==============");
        System.out.printf("%-5s %-18s %12s%n", "No.", "Item", "Price");
        System.out.println("-------------------------------------------");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-5d %-18s Rp %,9d%n", (i + 1), orders[i], orderPrices[i]);
        }
        System.out.println("-------------------------------------------");
        System.out.printf("%-24s Rp %,9d%n", "TOTAL COST", total);
        System.out.println("===========================================");

        input.close();
    }
}
    
