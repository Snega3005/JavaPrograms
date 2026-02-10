package Arrays;

import java.util.Arrays;
import java.util.Scanner;



public class CountOddNos {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Give size of array: ");
		int size = sc.nextInt();
		int[] arr = new int[size];
		System.out.println("Enter the elements:");
		for(int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		
		int oddcount = 0;
		System.out.println("Print the elements of array:");
		
		System.out.println(Arrays.toString(arr));
		
		for(int i = 0; i < size; i++) {
			if(arr[i] % 2 != 0) {
				oddcount++;
			}
		}
		System.out.println("OddCount of an given array is : " + oddcount);
		
	}
	
}
