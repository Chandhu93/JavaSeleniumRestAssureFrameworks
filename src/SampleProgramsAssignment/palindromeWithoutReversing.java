package SampleProgramsAssignment;

import java.util.Scanner;

public class palindromeWithoutReversing {

	public static void main(String[] args) { 
		
		Scanner s=new Scanner(System.in);
		String  input=s.nextLine();
		boolean flag=true;
		for(int i=0,j=input.length()-1;i<input.length()/2;i++,j--) {
			if(input.charAt(i)!=input.charAt(j)) {
				flag=false;
				break;
				
			}
		}
		if(flag) {
			System.out.println("the given string is palindrome");
		}
		else{
			System.out.println("the given string string is not plindrome");
		}
		s.close();
	}

}
