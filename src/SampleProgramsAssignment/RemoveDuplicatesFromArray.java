package SampleProgramsAssignment;

import java.util.LinkedHashSet;

public class RemoveDuplicatesFromArray 
{
public static void main(String[] args) 
{
	int[] arr= {1,2,3,4,1,2};
	LinkedHashSet<Integer> hs=new LinkedHashSet<Integer>();
	for(int i=0;i<arr.length;i++)
	{
		hs.add(arr[i]);
	}
	System.out.println(hs);
}
}
