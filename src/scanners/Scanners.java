
package scanners;

import java.util.Scanner;

public class Scanners {


    public static void main(String[] args) {
      //Scanner Objact Create 
      Scanner sc = new Scanner(System.in);
      
      int num1;
      int num2;
      int sum;
      System.out.println("Enter number");
      num1 = sc.nextInt();
      System.out.println("Enter number");
      num2 = sc.nextInt();
      sum = num1+num2;
      
      System.out.println(sum);
      System.out.println("Git Pulled");
    }
    
}
