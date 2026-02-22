package SampleProgramsAssignment;

import java.util.Scanner;

public class RemoveDupliacteFromArray {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the size of Array");
		int size=scan.nextInt();
		int [] arr =new int[size];
		System.out.println("Enter "+ size+" Elements");
		for(int i=0;i<size;i++) {
			arr[i]=scan.nextInt();
		}
		int index=0;
		for(int i=0;i< arr.length;i++) {
			boolean isDuplicate = false;
			for(int j=0;j<index;j++) {
				if(arr[i]==arr[j]) {
					isDuplicate= true; 
					break;
				}
			}
			if(!isDuplicate) {
				arr[index]=arr[i];
				index++;
			}
		}
		for(int i=0;i<index;i++) {
			System.out.print(arr[i]+" ");
		}
		scan.close();
          
	}

}
