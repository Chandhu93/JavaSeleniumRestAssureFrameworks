
package SampleProgramsAssignment;

import java.util.Scanner;

public class Recurrsion {
  static String rev="";
	
	public static void main (String [] args) {
		Scanner s=new Scanner(System.in);
		String input=s.nextLine();
		int l=input.length()-1;
		
		 reva( input,l);
		 if(s.equals(rev)) {
				System.out.println("The given string is palindrome");
				}
				else {
					System.out.println("The given string is palindrome");
				}
		 s.close();
	}

		public static void reva(String s1,int l1) {
			rev=rev+s1.charAt(l1);
			l1--;
			if(l1>=0) {
				reva(s1,l1);	
		}
			
		

	
}
}

