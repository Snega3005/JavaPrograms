package Basics;

import java.nio.channels.Pipe;
import java.util.Scanner;

public class AreaOfCircle {
        public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter Radius");
			double radius = sc.nextDouble();
			
			double area = Math.PI * radius* radius;
			System.out.println("Area : " + area);
			
			final double PI = 3.14159; 
			
			double pi = 3.14549;
			double areaa = pi * radius * radius;
			
		}
}
