package Patternss;

import java.util.Scanner;

public class Pattern1 {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		
		/* n = 5  
		    #####
		    #####
		    #####
		    #####
		    #####
		 */
		
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < n; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}


// if stars --  to print start with i = 0
// if numbers -- to print start with i = 1