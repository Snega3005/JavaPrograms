package Basics;

import java.util.Scanner;

public class LargestDigitInNum {
   public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n = sc.nextInt();
		
		int largest = 0;
		while(n > 0) {
			int last = n % 10;
			if(last > largest) {
				largest = last;
			}
			n = n/ 10;
		}
		System.out.println(largest + " is the largest in this number");
		
 }
}

//class Main {
//	public static void main(String[] args) {
//		Scanner scanner = new Scanner(System.in);
//		String input = scanner.nextLine();
//		System.out.println(firstChar(input));
//	}
//	public static char firstChar(String value) {
//		char ch = value.charAt(0);
//		return ch;
//	}
//}
