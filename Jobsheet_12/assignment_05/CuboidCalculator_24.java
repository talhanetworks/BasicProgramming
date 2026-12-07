package assignment_05;
import java.util.Scanner;
import java.util.Arrays;
public class CuboidCalculator_24 {

    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        int length, width , height, area, volume;

        System.out.print("Enter the Length: ");
        length = input.nextInt();
        System.out.print("Enter the Width: ");
        width = input.nextInt();
        System.out.print("Enter the Height: ");
        height = input.nextInt();

        area = calculateArea(length, width);
        System.out.println("The Area of the Cuboid is: " + area);

        volume = calculateVolume(length, width, height);
        System.out.println("The Volume of the Cuboid is: " + volume);


        System.out.println("Surface 1: " + calculateCuboidSurfaceArea(4, 3, 5));
        System.out.println("Volume 1: " + calculateVolume(5, 4, 3));

        System.out.println("Surface 2: " + calculateCuboidSurfaceArea(2, 2, 2));
        System.out.println("Volume 2: " + calculateVolume(2, 2, 2));

        System.out.println("Surface 3: " + calculateCuboidSurfaceArea(6, 4, 3));
        System.out.println("Volume 3: " + calculateVolume(3, 6, 4));

    }
    static int calculateArea(int length, int width){
        int area = length * width;
        return area;
    }
    static int calculateVolume( int lenght , int width, int height){
        int volume = lenght * width * height;
        return volume;
    }
    static int calculateCuboidSurfaceArea(int length, int width, int height){
        
        int base = calculateArea(length, width);
        int front = calculateArea(length, height);
        int side = calculateArea(width, height);
         return 2 * (base + front + side);
        }
}


