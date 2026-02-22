
package SampleProgramsAssignment;

import java.util.Scanner;

public class OccuranceWithIndex {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int size=scan.nextInt();
		int [] arr=new int[size];
		boolean [] visited=new boolean[size];
		System.out.println("Enter "+size+ " Elements");
		for(int i=0;i<size;i++) {
			arr[i]=scan.nextInt();			
		}
		for(int i=0;i<arr.length;i++) {
			if(visited[i]) continue;
			int count=1;
			String index=i+" "; 	
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					count++;
					index=index+j+" ";
					visited[j]=true;
				}
			}
			System.out.println("Element "+arr[i]+" Occured "+count+" times at the Indexes "+index);
		}
		scan.close();
	}

}
