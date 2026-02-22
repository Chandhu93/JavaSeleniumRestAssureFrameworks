package SampleProgramsAssignment;

import java.util.Arrays;
import java.util.List;

public class PrintUniqueInArray 
{
public static void main(String[] args) 
{
	Integer[] arr= {1,3,4,2,3,4};
	List<Integer> l = Arrays.asList(arr);
	for(int i=0;i<l.size();i++)
	{
		int temp=l.get(i);
		if(l.indexOf(temp)==l.lastIndexOf(temp))
		{
			System.out.print(arr[i]+" ");
		}
	}  
}
}
