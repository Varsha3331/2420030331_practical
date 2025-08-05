package myproject;
import java.util.*;
public class employee_details{
public static void main (String args[]) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Employee Salery");
 System.out.println("Employee ID");
 long id=sc.nextLong();
 System.out.println("Basic Salery ");
 double ba=sc.nextDouble();
 System.out.println("HRA ");
 double hra=sc.nextDouble();
 System.out.println("DA");
 float da=sc.nextFloat();
 System.out.println("Employee PF");
 float pf=sc.nextFloat();
 double  gross = ba+(hra*ba/100)+(da*ba/100)-(pf*ba/100)+1000;
 System.out.println("\n--- Salary Details ---");
    System.out.println("Employee ID: " + id);
    System.out.printf("Basic Salary: %.2f\n", ba);
    System.out.printf("HRA : %.2f\n", hra);
    System.out.printf("DA : %.2f\n", da);
    System.out.printf("PF : %.2f\n", pf);
    System.out.printf("Gross Salary: %.2f\n", gross);
    if (gross > 20000 && pf > 1000) {
        System.out.println("Status: Eligible for loan");
    } else {
        System.out.println("Status: Not Eligible for loan");
    }
    }
}