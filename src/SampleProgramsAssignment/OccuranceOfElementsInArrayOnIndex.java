package SampleProgramsAssignment;

import java.util.Scanner;

public class OccuranceOfElementsInArrayOnIndex {

	public static void main(String[] args) {
		System.out.println("Enter the size of the Array");
		Scanner scan=new Scanner(System.in);
		int size=scan.nextInt();
		int [] arr=new int[size];
		System.out.println("Enter the "+size+" Elements");
		for(int i=0;i<size;i++) {
			arr[i]=scan.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			boolean dup=false;
			for(int j=0;j<i;j++) {
				if(arr[i]==arr[j]) {
					dup=true;
					break;
				}
			}
			if(!dup) {
				int count=0;
				for(int j=0;j<arr.length;j++) {
					if(arr[i]==arr[j]) {
						count++;
					}
				}
				System.out.println(arr[i]+"has occured "+count+" times");
				
			}
		}
			scan.close();
		}

	}


