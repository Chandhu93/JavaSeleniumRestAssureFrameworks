package SampleProgramsAssignment;

import java.util.Arrays;

public class RightRotationOfArray 
{
	public static void main(String[] args) 
	{
		String s="Hi I am Ram";
		String[] arr = s.split(" ");
		for(int i = 0;i<arr.length;i++)
		{
			String temp=arr[arr.length-1];
			for(int j=arr.length-2;j>=0;j--)
			{
				arr[j+1]=arr[j];
			}
			arr[0]=temp;
		}
		System.out.println(Arrays.toString(arr));
	}
}
