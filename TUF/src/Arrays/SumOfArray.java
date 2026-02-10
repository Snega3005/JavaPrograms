package Arrays;

import java.util.Scanner;

public class SumOfArray {
     public static void main(String[] args) {
		int size = 5;
		int[] arr = new int[size];
		Scanner sc = new Scanner(System.in);
		
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int sum = 0;
		
		for(int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		System.out.println(sum);
	}
}
