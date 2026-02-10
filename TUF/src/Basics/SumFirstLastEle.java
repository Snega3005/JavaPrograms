package Basics;

import java.util.Scanner;

public class SumFirstLastEle {
        public static void main(String[] args) {
			//int[] nums = {2,3,4,5,6};
			
        	Scanner sc = new Scanner(System.in);
        	
        	// Ask user how many elements
            System.out.print("Enter the number of elements: ");
            int n = sc.nextInt();
            
            int[] nums = new int[n];
            
            // Take array input
            System.out.println("Enter " + n + " elements:");
            for (int i = 0; i < n; i++) {
                nums[i] = sc.nextInt();
            }
            
            System.out.println("Array elements are:");
            for (int i = 0; i < n; i++) {
                System.out.print(nums[i] + " ");
            }
            System.out.println(); // for new line
            
           // Call method
            int ans = sumFirstLast(nums);

            System.out.println("Sum of first and last element: " + ans);

            sc.close();
		    
			
		}
        public static int sumFirstLast(int[] nums) {
        	if(nums.length == 0) {
        		return 0;
        	}
        	int first = nums[0];
        	int last = nums[nums.length - 1];
        	
        	return first + last;
        }
}


    
       

    
       
        

       
        

     


//static - don't want to create object
//non - static method - must create object class