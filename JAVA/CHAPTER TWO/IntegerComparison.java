/*Write an application that asks the user to enter one integer, obtains it from the user and displays whether the number and its square are greater than, equal to, not equal to, or less than the number 100.*/

import java.util.Scanner;

public class IntegerComparison {
  public static void main (String[] args){
    Scanner input = new Scanner(System.in);
    
    System.out.print ("Enter an integer: ");
    int number = input.nextInt();
    
    int square = number * number;
    int total = number + square;
    System.out.println(total);
    
    if (total > 100){
      System.out.printf("%d > 100,%n", total);
    }
    
     if (total < 100){
      System.out.printf("%d < 100,%n", total);
    }
    
     if (total == 100){
      System.out.printf("%d == 100,%n", total);
    }
    
     if (total != 100){
      System.out.printf("%d != 100,%n", total);
    }
    
  
  }
}
