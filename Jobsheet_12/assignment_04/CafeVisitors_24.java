package assignment_04;
import java.util.Scanner;
import java.util.Arrays;
public class CafeVisitors_24 {
    static void listvisitores (String ... visitorNames) {
        System.out.println("Visitor Name:");
        for (int i = 0; i < visitorNames.length; i++) {
            System.out.println("- " + visitorNames[i]);
        }
    }
    public static void main (String[] args){
        listvisitores("John", "Alice", "Bob", "Eve");
        //listvisitores("Charlie");
        //listvisitores("Frank", "Grace", "Hannah", "Ivy", "Jack");
        
    }
    
}
