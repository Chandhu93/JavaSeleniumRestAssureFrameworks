package SampleProgramsAssignment;

import java.util.Scanner;

public class OccranceWithoutMap {

	public static void main(String[] args) {
		System.out.println("Please enter the Sentence to be checked");
		Scanner scan=new Scanner(System.in);
	String s=scan.nextLine();
	String [] str=s.split(" ");
	for(int i=0;i<str.length;i++) {
		boolean iscounted=false;
		for(int j=0;j<i;j++) {
			if(str[i].equals(str[j])) {
				iscounted=true;
				break;
			}
		}
		if(!iscounted) {
			int count=0;
			for(int j=0;j<str.length;j++) {
				if(str[i].equals(str[j])) {
					count++;
				}
				
			}if(count>1) {
			System.out.println(str[i]+" occured "+ count);
		}
	}
	
	}
	scan.close();
}
}