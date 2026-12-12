package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class SumNnumber_23 {

        static int sumRecursive( int n , int type){
            if ( n==0)  return 0;
            int value = ( type == 1) ? (2*n-1) : (2*n);
            return value + sumRecursive(n - 1, type);
        }
    
    static int sumIterative(int n, int type) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total += (type == 1) ? (2 * i - 1) : (2 * i);
        }
        return total;
    }

    static String series(int n, int type) {
        String s = "";
        for (int i = 1; i <= n; i++) {
            int v = (type == 1) ? (2 * i - 1) : (2 * i);
            s += v + (i < n ? " + " : "");
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        System.out.print("Type (1 = Odd, 2 = Even): ");
        int type = sc.nextInt();

        System.out.println("Recursive:");
        System.out.println(series(n, type) + " = " + (sumRecursive(n, type)));
        System.out.println("Iterative:");
        System.out.println(series(n, type) + " = " + sumIterative(n, type));
    }

}

