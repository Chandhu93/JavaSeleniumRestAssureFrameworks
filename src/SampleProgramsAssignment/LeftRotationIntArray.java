package SampleProgramsAssignment;

import java.util.Arrays;

public class LeftRotationIntArray 
{
	public static void main(String[] args) 
	{
		int[] arr= {0,4,2,1,7,8,4,3,2};
		for(int i = 0;i<2;i++) {
			 int temp = arr[0];
			for(int j=0;j<arr.length-1;j++)
			{
				arr[j]=arr[j+1];
			}
			arr[arr.length-1]=temp;
		}
		System.out.println(Arrays.toString(arr));
	}
}

