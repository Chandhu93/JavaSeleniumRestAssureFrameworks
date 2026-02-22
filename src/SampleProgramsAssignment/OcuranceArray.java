package SampleProgramsAssignment;

import java.util.LinkedHashMap;

public class OcuranceArray 
{
public static void main(String[] args) 
{
	int[] arr= {1,2,1,3,4,2,3};
	LinkedHashMap<Integer, Integer> hs=new LinkedHashMap<Integer, Integer>();
	for(int i=0;i<arr.length;i++)
	{
		if(hs.containsKey(arr[i]))
		{
			hs.put(arr[i], hs.get(arr[i])+1);
		}
		else
		{
			hs.put(arr[i], 1);
		}
	}
	System.out.println(hs);
}
}
