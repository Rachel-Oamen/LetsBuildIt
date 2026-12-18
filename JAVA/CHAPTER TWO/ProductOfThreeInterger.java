// Calculate the product of three interger

import java.util.Scanner;

public class ProductOfThreeInterger {
  public static void main (String[] args){
    Scanner input = new Scanner(System.in);
    
    System.out.print ("Enter first integer: ");
    int X = input.nextInt();
    
    System.out.print ("Enter second integer: ");
    int Y = input.nextInt();
    
    System.out.print ("Enter first integer: ");
    int Z = input.nextInt();
    
    int result = X * Y * Z; 
    System.out.printf("The product is %d%n", result);
    //System.out.println ("The product is %d%n", (X * Y * Z ));
  }
}
    
    
    
    
    
    


