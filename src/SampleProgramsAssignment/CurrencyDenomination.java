package SampleProgramsAssignment;

import java.util.Scanner;

public class CurrencyDenomination {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the Amount");
		int amount=s.nextInt();
		int [] notes= {500,200,100,50,20,10,5,2,1};
		System.out.println("Currency Denomination");
		for(int note : notes) {
			if(amount>=note) {
				int count=amount/note;
				amount=amount%note;
				System.out.println(note+" : "+count);
			}
			//System.out.println(note+" "+count);
		}
s.close();
	}

}
