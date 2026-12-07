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
    

