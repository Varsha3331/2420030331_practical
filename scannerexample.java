package myproject;
import java.util.*;

public class scannerexample{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int a = sc.nextInt();
        System.out.println("Enter a boolean value:");
        boolean b = sc.nextBoolean();
        System.out.println("Enter a long number:");
        long l = sc.nextLong();
        System.out.println("Enter a word:");
        String s = sc.next();
        sc.nextLine();  // consume leftover newline
        System.out.println("Enter a full line:");
        String nl = sc.nextLine();
        System.out.println("Integer: " + a);
        System.out.println("Boolean: " + b);
        System.out.printf("Long: %d\nString: %s\n", l, s);
        System.out.printf("New line: %s\n", nl);
        sc.close(); 
    }
}
