package Basics;

import java.util.Scanner;

/*
n = 4
o/p = 1
-----------
n = 14
o/p = 2

*/
public class CountDigitsOfNum {
      public static void main(String[] args) {
    	  Scanner sc = new Scanner(System.in);
    	  System.out.println("Enter the digit :");
    	  int n = sc.nextInt();
    	  int count = 0;
    	  
    	  if(n == 0) {
    		  count = 1;
    	  }
    	  else {
    		  while(n>0) {
        		  int last = n % 10;
        		  count++;
        		  n = n / 10;
        	  } 
    	  }
    	  
    	  System.out.println("Count of this number is : " + count);
	}
}
