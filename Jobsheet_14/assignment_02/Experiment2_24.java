package assignment_02;
import java.util.Scanner;
import java.util.Arrays;
public class Experiment2_24 {
    static int calculatePower ( int x , int y ){
        if ( y ==0 ){
            return 1;
        }
        return x * calculatePower(x, y - 1);
    }

    public static void main ( String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number to calculate: ");
        int number = sc.nextInt();
        System.out.print("Exponent: ");
        int exponent = sc.nextInt();
        System.out.println(calculatePower(number, exponent));
    }  

}
