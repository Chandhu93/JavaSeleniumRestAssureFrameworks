package SampleProgramsAssignment;

import java.util.Scanner;

public class RemoveDuplicatesFromStringArray {

	public static void main(String[] args) {
		System.out.println("Enter the Sentence");
		Scanner scan=new Scanner(System.in);
		String s=scan.nextLine();
		String [] str=s.split(" ");
		int count=0;
		for(int i=0;i<str.length;i++) {
			boolean dup=false;
			for(int j=0;j<count;j++) {
				if(str[i].equals(str[j])) {
					dup=true;
					break;
				}
			}
			if(!dup) {
				str[count]=str[i];
				count++;
			}
		}
		for(int i=0;i<count;i++) {
			System.out.print(str[i]+" ");
		}

	}

}
