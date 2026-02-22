package SampleProgramsAssignment;

import java.util.Scanner;

public class PrintOnlyDuplicateInTheSentence {

	public static void main(String[] args) {
System.out.println("Enter the Sentence");
Scanner scan=new Scanner(System.in);
String s=scan.nextLine();
String [] str=s.split(" ");
for(int i=0;i<str.length;i++) {
	boolean dup=false;
	for(int j=0;j<i;j++) {
		if(str[i].equals(str[j])) {
			dup=true;
			break;
		}
	}
	if(!dup) {
		int count=0;
		for(int j=0;j<str.length;j++) {
			if(str[i].equals(str[j])) {
				dup=true;
				count++;
			}
		}
		if(count>1) {
			System.out.println(str[i]);
		}
	}
}
	}

}
