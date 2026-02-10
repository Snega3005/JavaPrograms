package Patternss;


public class Pattern7 {
	public static void main(String[] args) {
		
		int n = 5;
		/*
		       &
		      &&&
		     &&&&&
		    &&&&&&&
		   &&&&&&&&&
		 
		 */
		
		// spaces, print star, spaces
		// 3 for loop + one outer for loop
		
		for(int i = 0; i < n; i++) {
			//spaces
			for(int j = 0; j < n - i -1; j++) {
				System.out.print(" ");
			}
			//stars
			for(int j = 0; j < 2 * i +1; j++) {
				System.out.print("*");
			}	
			
			//spaces
			for(int j = 0; j < n - i - 1; j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}
}
