package Basics;


import java.util.Scanner;

public class PrintXNnoOfTimes {
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter X: ");
	int x =sc.nextInt();
	System.out.println("Enter Y: ");
	int N = sc.nextInt();
	System.out.println("X in Y number of times");
	PrintXNnoOfTimes sol = new PrintXNnoOfTimes();
	sol.printX(x,N);
	
  }
   public void printX(int x, int N) {
	   if(N <= 0) {
		   System.out.println("Invalid number of times");
		   return;
	   }
	   
	   for(int i = 0; i < N; i++) {
		   System.out.print(x);
		   if(i < N - 1) {
			   System.out.print(" ");
		   }
		   
	   }
	   System.out.println();
	   
   }
   
}
