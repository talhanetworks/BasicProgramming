package BasicProgramming.Jobsheet_11.assignment_02;
import java.util.Scanner;
public class Experiment_02 {
    public static void main(String[] args) {
        // Scanner input = new Scanner(System.in);
        // int row , col;
        // String name, choice;
        // String audience [][] = new String[4][2];
        // while(true){
        //     System.out.print("Enter name: ");
        //     name = input.nextLine();
        //     System.out.print("Enter row: ");
        //     row = input.nextInt();
        //     System.out.print("Enter column: ");
        //     col = input.nextInt(); 

        //     audience[row-1][col-1] = name;
        //     System.out.print("Add another audience member? (y/n): ");
        //     choice = input.next();

         Scanner input = new Scanner(System.in);
        int menu, row, col;
        String name, choice;
        String[][] audience = new String[4][2];   // 4 rows, 2 columns

        while (true) {
            // show the menu and read the user's choice
            System.out.println("\n=== MENU ===");
            System.out.println("1. Add audience");
            System.out.println("2. Show audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu: ");
            menu = input.nextInt();
            input.nextLine();   

                       if (menu == 1) {
                while (true) {
                    System.out.print("Enter name: ");
                    name = input.nextLine();
                    System.out.print("Enter row (1-4): ");
                    row = input.nextInt();
                    System.out.print("Enter column (1-2): ");
                    col = input.nextInt();
                    input.nextLine();   
                   

                    if (row < 1 || row > 4 || col < 1 || col > 2) {
                        System.out.println("Invalid seat! Row must be 1-4 and column 1-2.");
                    } else {
                        audience[row - 1][col - 1] = name;   
                        
                    }

                    System.out.print("Add another audience member? (y/n): ");
                    choice = input.nextLine();
                    if (choice.equalsIgnoreCase("n")) {
                        break;      
                    }
                }
            } else if (menu == 2) {
                System.out.println("\n=== AUDIENCE LIST ===");
                for (int i = 0; i < audience.length; i++) {
                    for (int j = 0; j < audience[i].length; j++) {
                        if (audience[i][j] == null) {
                            System.out.print("-\t");                  // empty seat
                        } else {
                            System.out.print(audience[i][j] + "\t");
                        }
                    }
                    System.out.println();
                }
            } else if (menu == 3) {
                System.out.println("Program exited.");
                break;      
                
            } else {
                System.out.println("Invalid menu choice!");
            }
        }

            input.nextLine();
        }
    }


        //1.the elements of an array filled form scanner in order starting from 0 bcs arrays are indexed data starting from 0. if you skip one of them then it will be null. so it might cause an error if you try to access the null value.

        //




