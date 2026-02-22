package sampleProgramsString;

import java.util.Scanner;

public class OccuranceOfCharctersInWord {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Word");
		String s=scan.nextLine();
		for(int i=0;i<s.length();i++) {
			boolean dup=false;
			for(int j=0;j<i;j++) {
				if(s.charAt(i)==s.charAt(j)) {
					dup=true;
					break;
				}
			}
			if(!dup) {
				int count=0;
				for(int j=0;j<s.length();j++) {
					if(s.charAt(i)==s.charAt(j)) {
						count++;
					}
				}
				System.out.println(s.charAt(i)+" "+ count);
			}
		}
scan.close();
	}
	}

