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
