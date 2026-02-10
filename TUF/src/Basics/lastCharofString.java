package Basics;

import java.util.Scanner;

public class lastCharofString {
      public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String : ");
		String s = sc.nextLine();
		
		char last = s.charAt(s.length()-1);
		System.out.println("The last char of string is : " + last);
	}
}
