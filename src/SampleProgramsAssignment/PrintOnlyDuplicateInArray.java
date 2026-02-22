package SampleProgramsAssignment;

import java.util.Scanner;

public class PrintOnlyDuplicateInArray {

	public static void main(String[] args) {
	System.out.println("Enter the Sentence");
		Scanner scan=new Scanner(System.in);
		String s=scan.nextLine();
		String [] str=s.split(" ");
		
		for(int i=0;i<str.length;i++) {
			boolean isCount=false;
			for(int j=0;j<i;j++) {
				if(str[i].equals(str[j])) {
					isCount=true;
					break;
				}
			}
			if(!isCount) {
				int count=0;
				for(int j=0;j<str.length;j++) {
					if(str[i].equals(str[j])) {
						count++;
					}
				}
				if(count>1) {
					System.out.println(str[i]);
				}
			}
		}
		scan.close();
	}
	}