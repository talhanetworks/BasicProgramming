package BasicProgramming.Jobsheet_13.assignment_02;
import java.util.Scanner;
import java.util.Arrays;
public class Employee_24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    Scanner input = new Scanner(System.in);
     System.out.print("Enter the number of employees: ");
        int numEmployees = sc.nextInt();
        sc.nextLine();

        String[] names = new String[numEmployees];
        int[][] hours = new int[numEmployees][5];

        for (int i = 0; i < numEmployees; i++) {
            System.out.print("\nEnter name of employee #" + (i + 1) + ": ");
            names[i] = sc.nextLine();

            for (int day = 0; day < 5; day++) {
                while (true) {
                    System.out.print("  Working hours for Day " + (day + 1) + " (0-12): ");
                    int inputHours = sc.nextInt();

                    if (inputHours >= 0 && inputHours <= 12) {
                        hours[i][day] = inputHours;
                        break;
                    } else {
                        System.out.println("Invalid hours, please try again!");
                    }
                }
            }
            sc.nextLine();
        }
        System.out.println("\n--- Employee Summary  Total, Max and Overtime Status ---");
        for (int i = 0; i < numEmployees; i++) {
            int totalHours = 0;
            for (int day = 0; day < 5; day++) {
                totalHours += hours[i][day];
            }
            int maxHours = findMaxHours(hours[i]);
            String status = determineOvertimeStatus(totalHours);

            System.out.println(names[i] + " ---> Total: " + totalHours
                    + ", (Max in a day: " + maxHours + " hours)"
                    + ", Status: " + status);
        }


        System.out.println("\n--- Daily Totals (All Employees) ---");
        int highestDayTotal = -1;
        int highestDayNumber = 1;
        int lowestDayNumber = 1;
        int lowestDayTotal = Integer.MAX_VALUE;


        for (int day = 0; day < 5; day++) {
            int dayTotal = 0;
            for (int i = 0; i < numEmployees; i++) {
                dayTotal += hours[i][day];
            }

            System.out.println("Day " + (day + 1) + ": " + dayTotal + " hours");

            if (dayTotal > highestDayTotal) {
                highestDayTotal = dayTotal;
                highestDayNumber = day + 1;
            }
            if (dayTotal < lowestDayTotal) {
                lowestDayTotal = dayTotal;
                lowestDayNumber = day + 1;
            }
            
        }

        System.out.println("Highest working hours day: Day " + highestDayNumber
                + " (" + highestDayTotal + " hours)");
        System.out.println("Lowest working hours day: Day " + lowestDayNumber
                + " (" + lowestDayTotal + " hours)");

        sc.close();
    }
    public static int findMaxHours(int[] empHours) {
        int max = empHours[0];
        for (int i = 1; i < empHours.length; i++) {
            if (empHours[i] > max) {
                max = empHours[i];
            }
        }
        return max;
    }
    public static String determineOvertimeStatus(int totalHours) {
        if (totalHours > 40) {
            return "OVERTIME";
        } else {
            return "NO OVERTIME";
        }
    }
}
