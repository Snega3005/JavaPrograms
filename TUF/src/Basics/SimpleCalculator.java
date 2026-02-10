package Basics;

import java.util.Scanner;

import javax.naming.CannotProceedException;
import javax.swing.event.SwingPropertyChangeSupport;
import javax.swing.plaf.basic.BasicSplitPaneDivider;


public class SimpleCalculator {
      public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number");
		double num1 = sc.nextDouble();
		
		System.out.println("Enter operator : (+, -, * , /)");
		char op = sc.next().charAt(0);
		
		System.out.println("Enter second number");
		double num2 = sc.nextDouble();
		
		double result;
		
		switch(op) {
		   case '+':
			   result = num1 + num2;
			   System.out.println("Addition Result: " + result);
			   break;
		   case '-':
			   result = num1 - num2;
			   System.out.println("Subtraction Result: " + result);
			   break;
		   case '*':
			   result = num1 * num2;
			   System.out.println("Multiply Result: " + result);
			   break;
		   case '/':
			   if(num2 != 0) {
				   result = num1 / num2;
				   System.out.println("Division Result: " + result);
			   }else {
				   System.out.println("Cannot Divide by zero");
			   }
			   break;
			default:
				System.out.println("Invalid Input");
			   
		}
		
	}
}
