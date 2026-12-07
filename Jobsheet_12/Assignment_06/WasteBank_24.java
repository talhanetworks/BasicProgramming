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