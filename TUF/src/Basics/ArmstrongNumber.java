package Basics;

import java.util.Scanner;

public class ArmstrongNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number: ");
		int n = sc.nextInt();
		
		int count = 0;
		int temp = n, sum = 0, prod = 1;
		
		// to find count
		while(n > 0) {
			n = n / 10;
			count++;
		}
		
		// to find armstrong
		n = temp;
		while(n > 0) {
			int last = n % 10;
			for(int i = 1;i <= count; i++) {
				prod = prod * last;
			}
			sum = sum + prod;
			prod = 1;
			n = n / 10;
		}
		if(temp == sum) {
			System.out.println(temp + " is a Armstrong");
		} else {
			System.out.println(temp + " is not a Armstrong");
		}
		
	}
}
