package assignment_03;
import java.util.Scanner;
import java.util.Arrays;
public class Experiment3_24 {
    static double calculateProfit( double balance, int years){
        if (years == 0){
            return balance;
        }else{
            return ( 1.11 * calculateProfit( balance, years - 1));
        }
    }
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Initaial Balance amount: ");
        int initalBalance = sc.nextInt();
        System.out.print("Invistment Durtation years: ");
        int InvistmentDuration = sc.nextInt();

        /*System.out.print("Balance after "+ InvistmentDuration + " years: ");
        System.out.printf(calculateProfit(initalBalance, InvistmentDuration)); 
        */
         System.out.printf("Balance after %d years: %.2f%n", InvistmentDuration, calculateProfit(initalBalance, InvistmentDuration));



    }
    
}
