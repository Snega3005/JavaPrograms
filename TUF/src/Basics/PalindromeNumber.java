package Basics;

import java.util.Scanner;

public class PalindromeNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		
		int revNum = 0;
		int temp = n;
		
		while(n > 0) {
			int last =  n % 10;
			revNum = revNum * 10 + last;
			n /= 10;
		}
		if(temp == revNum) {
			System.out.println(temp + " is a Palindorme");
		}else {
			System.out.println(temp + " is Not a palindorme");
		}
		
		
	}
}
