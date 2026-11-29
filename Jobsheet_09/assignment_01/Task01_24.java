package BasicProgramming.Jobsheet_09.assignment_01;
import java.util.Scanner;
import java.util.Arrays;
public class Task01_24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] numbers = new int[4];
        numbers[0] = 5;
        numbers[1] = 13;
        numbers[2] = -7;
        numbers[3] = 17;
        
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        for (int number : numbers){
            System.out.println(number);
        }
        System.out.println(Arrays.toString(numbers));

    }
}