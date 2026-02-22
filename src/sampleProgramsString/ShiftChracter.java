package sampleProgramsString;

import java.util.Scanner;

public class ShiftChracter {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the word");
		String s=scan.nextLine();
		String output="";
		for(int i=0;i<s.length();i++) {
			 char ch = s.charAt(i);
			 char nextChar =(char) (ch+1);
			 output=output+nextChar;
		}
		System.out.println(output);
		scan.close();
	}

}
