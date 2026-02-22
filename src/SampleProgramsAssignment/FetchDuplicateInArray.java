 package SampleProgramsAssignment;

import java.util.Arrays;
import java.util.List;

public class FetchDuplicateInArray 
{
public static void main(String[] args) 
{
	Integer[] arr= {1,2,3,4,2,3,4};
	List<Integer> l = Arrays.asList(arr);
	for(int i=0;i<l.size();i++)
	{
		if(l.indexOf(arr[i])!=l.lastIndexOf(arr[i]) && i==l.indexOf(arr[i]))
		{
			System.out.print(arr[i]+" ");
		}
	}	
}
}
