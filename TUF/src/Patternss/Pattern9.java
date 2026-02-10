package Patternss;

public class Pattern9 {
	
	    public static void main(String[] args) {
	        int N = 5;

	        // Create an instance of Solution class
	        Solution sol = new Solution();

	        sol.pattern9(N);
	    }
	    
}
class Solution {
    public void pattern9(int n) {
        //upper part
        for(int i = 0; i < n; i++) {
            //spaces
            for(int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            //stars
            for(int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }
            //spaces
            for(int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
        // lower part
        for(int i = 0; i < n ; i++) {
            //spaces
            for(int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            //stars
            for(int j = 0; j < 2 * n - 1 - (2 * i); j++) {
                System.out.print("*");
            }

            //spaces
            for(int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

/*
    
        * 
       ***
      *****
     *******
    *********
    *********
     *******
      *****
       ***
        *
        
    
 */
