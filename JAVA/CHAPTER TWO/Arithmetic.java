/*Write an application that asks the user to enter two integers, obtains them from
the user and prints the square of each, the sum of their squares, and the difference of the squares (first number squared minus the second number squared)*/

import java.util.Scanner;

public class Arithmetic {
  public static void main (String[] args){
    Scanner input = new Scanner(System.in);
    
    System.out.print ("Enter first integer: ");
    int number1 = input.nextInt();
    
    System.out.print ("Enter second integer: ");
    int number2 = input.nextInt();
    
    int square1 = number1 * number1;
    int square2 = number2 * number2;
    int sum = square1 + square2;
    int difference = square1 - square2;
    
    System.out.printf("The sum of each number is %d and %d%n", square1, square2);
     System.out.printf("The sum of their square is %d%n", sum);
     System.out.printf("The difference of their square is %d%n", difference);
  }
}
    
    
    
    
    

