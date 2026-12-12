package assignment_03;
import java.util.Scanner;
import java.util.Arrays;
public class Experiment3_24 {
    static double calculateProfit( double balance, int years , double rate){
        if (years == 0){
            return balance;
        }else{
          //  return ( 1.11 * calculateProfit( balance, years - 1));
          return ( 1 + rate / 100) * calculateProfit(balance, years - 1, rate);
        }
    }
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Initaial Balance amount: ");
        int initalBalance = sc.nextInt();
        System.out.print("Invistment Durtation years: ");
        int InvistmentDuration = sc.nextInt();
        int totalprofit =0;

        /*System.out.print("Balance after "+ InvistmentDuration + " years: ");
        System.out.printf(calculateProfit(initalBalance, InvistmentDuration)); 
        */
         System.out.printf("Balance after %d years: %.2f%n", InvistmentDuration, calculateProfit(initalBalance, InvistmentDuration , totalprofit));
         System.out.println("5%      : " + calculateProfit(100000, 3, 5));
         System.out.println("10%    : " + calculateProfit(100000, 3, 10));
    }
    
}
