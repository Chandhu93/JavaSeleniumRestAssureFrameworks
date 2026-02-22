package SampleProgramsAssignment;

import java.util.Scanner;

public class PrintUniqueFromArray {

	public static void main(String[] args) {
		System.out.println("Enter the Size of an Array");
		Scanner scan=new Scanner(System.in);
		int size=scan.nextInt();
		int [] arr=new int[size];
		System.out.println("Enter the "+size+" elements");
		for(int i=0;i<size;i++) {
			arr[i]=scan.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			boolean dup=true;
			for(int j=0;j<arr.length;j++) {
				if(i!=j && arr[i]==arr[j]) {
					dup=false;
					break;
				}
			}
			if(dup) {
				System.out.print(arr[i]+" ");
			}
			
		}
scan.close();
	}

}
