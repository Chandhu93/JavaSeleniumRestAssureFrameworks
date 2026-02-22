package JavaConcept;

import java.util.Scanner;

public class Recursion {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number greater than 1");
		int num = sc.nextInt();
		
		int result = factorial(num);
		
		System.out.println("Factrical of "+ num + " is "+ result);
		
		//printNumbers(1);
		
	}
	
	static int factorial(int n) {
		if(n==1) 				// remove this condition will get StackOverflowError
			return 1;
		
		return n*factorial(n-1);
	}
	
//	static void printNumbers( int n) {
//		if(n <=9) {
//			System.out.println(n);
//			printNumbers(n+1);
//		}
//	}
	
	
}
