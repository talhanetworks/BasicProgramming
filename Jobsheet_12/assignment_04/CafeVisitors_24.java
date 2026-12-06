package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class CafeVisitors_24 {
    static int calculateTotalPurchase(int... prices){
        int total = 0;
        for ( int price: prices){
            total += price;
        }
        return total;
    }
    static void listvisitores (int tableNO, String ... visitorNames) {
        System.out.println("Table No: " + tableNO);
        System.out.println("Visitor Name:");
        for (String name : visitorNames)
            System.out.println("- " + name);
        /*for (int i = 0; i < visitorNames.length; i++) {
            System.out.println("- " + visitorNames[i]);
        }*/
    }
    public static void main (String[] args){
        int total1= calculateTotalPurchase (15000);
        System.out.println("Total Purchase 1: " + total1);
        int total3= calculateTotalPurchase (10000, 20000, 30000);
        System.out.println("Total Purchase 2: " + total3);
        int total5= calculateTotalPurchase (5000, 10000, 15000, 20000, 25000);
        System.out.println("Total Purchase 3: " + total5);
        
        
        System.out.println();
        listvisitores(5, "John", "Alice", "Bob", "Eve");
        //listvisitores(2, "Charlie");
        //listvisitores(3, "Frank", "Grace", "Hannah", "Ivy", "Jack");
        
    }
    
}
