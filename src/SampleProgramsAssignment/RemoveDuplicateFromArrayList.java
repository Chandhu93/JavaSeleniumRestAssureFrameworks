package SampleProgramsAssignment;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class RemoveDuplicateFromArrayList 
{
public static void main(String[] args) 
{
	int[] arr= {1,2,3,1,2,4};
	ArrayList<Integer> l=new ArrayList<Integer>();
	for(int i=0;i<arr.length;i++)
	{
		l.add(arr[i]);
	}
	LinkedHashSet<Integer> hs=new LinkedHashSet<Integer>(l);
	System.out.println(hs);
}
}
