package Patternss;

public class Pattern2 {
      public static void main(String[] args) {
    	
    	  /* 
    	      &
    	      &&
    	      &&&
    	      &&&&
    	      &&&&&
    	  */
		int n = 5;
		// or start with 1 also
		for(int i = 0; i < n; i++) {
			for(int j = 0; j <=i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		//
		for(int i = 0; i < 5; i++) {
			for(int j = 0; j < n - i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
	}
}
