package Assignment_06;
import java.util.Scanner;
import java.util.Arrays;
public class CylinderCone_24 {
    public static double circleArea(double r) {
        return Math.PI * r * r;
    }
    public static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }
    public static double cylinderSurfaceArea(double r, double h) {
        double baseAreas = 2 * circleArea(r);
        double sideArea = 2 * Math.PI * r * h;
        return baseAreas + sideArea;
    }
    public static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;
        while (choice != 0) {
            System.out.println("\n=== CYLINDER & CONE CALCULATOR ===");
            System.out.println("1. Circle Area");
            System.out.println("2. Cylinder Volume");
            System.out.println("3. Cylinder Surface Area");
            System.out.println("4. Cone Volume");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("Program stopped. Goodbye!");
                break;
            }

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter radius (r): ");
                double r = sc.nextDouble();

                if (choice == 1) {
                    System.out.printf("Circle Area = %.2f\n", circleArea(r));
                } else {
                    System.out.print("Enter height (h): ");
                    double h = sc.nextDouble();

                    if (choice == 2) {
                        System.out.printf("Cylinder Volume = %.2f\n", cylinderVolume(r, h));
                    } else if (choice == 3) {
                        System.out.printf("Cylinder Surface Area = %.2f\n", cylinderSurfaceArea(r, h));
                    } else if (choice == 4) {
                        System.out.printf("Cone Volume = %.2f\n", coneVolume(r, h));
                    }
                }
            } else {
                System.out.println("Invalid option. Please choose 0-4.");
            }
        }

        sc.close();
    }
}
