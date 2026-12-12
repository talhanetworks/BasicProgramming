package assignment_02;
import java.util.Scanner;
import java.util.Arrays;
public class Experiment2_24 {
    static int calculatePower ( int x , int y ){
        if ( y ==0 ){
            System.out.print("1 = ");
            return 1;
        } else {
            System.out.print(x + "x");
        return x * calculatePower(x, y - 1);
        }
    }

    static int calculatePowerIterative(int x , int y ) {
        int result = 1;
        for ( int i =1; i <= y ; i++){
            result = result *x;
        }
        return result;

    }

    public static void main ( String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number to calculate: ");
        int number = sc.nextInt();
        System.out.print("Exponent: ");
        int exponent = sc.nextInt();
        System.out.println(calculatePower(number, exponent));
         int result = calculatePower(number, exponent);
         System.out.println(" " + result);

         System.out.println(calculatePowerIterative(number, exponent));
    }  

}
