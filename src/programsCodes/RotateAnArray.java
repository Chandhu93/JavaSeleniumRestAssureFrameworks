package programsCodes;

import java.util.Arrays;
import java.util.Scanner;

public class RotateAnArray {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);		
		System.out.print("Enter the key, to rotate the number of times");
		
		int key = sc.nextInt();
		int[] a= {1,2,3,4,5,6,7,8};
 		for(int i=1; i<key ; i++) {
			for(int j=0; j<a.length-1; j++) {
				int temp=a[j];
				a[j]= a[j+1];
				a[j+1]= temp;
			}
		}
 		System.out.print(Arrays.toString(a));
 	
	}

}
