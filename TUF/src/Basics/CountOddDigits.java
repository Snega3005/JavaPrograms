package Basics;

import java.util.Scanner;

public class CountOddDigits {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number : ");
		int n = sc.nextInt();
		
		int oddCount = 0;
		
		while(n > 0) {
			int last = n % 10;
			if(last % 2 != 0) {
				oddCount = oddCount + 1;
			}
			n = n / 10;
		}
		System.out.println("Total odd digitcount: " + oddCount);
		
	}
}
