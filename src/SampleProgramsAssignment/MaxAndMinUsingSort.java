package SampleProgramsAssignment;

import java.util.TreeSet;

public class MaxAndMinUsingSort 
{
	public static void main(String[] args) 
	{
		int[] arr= {1,5,8,3,9,2,0,10,10};
		TreeSet<Integer> ts=new TreeSet<Integer>();
		for(int i=0;i<arr.length;i++)
		{
			ts.add(arr[i]);
		}
		//System.out.println(ts);
		Integer[] a=new Integer[ts.size()];
		a=ts.toArray(a);
		
		int max=a[a.length-1];
		int smax=a[a.length-2];
		int tmax=a[a.length-3];
		System.out.println(max);
		System.out.println(smax);
		System.out.println(tmax);
	}
}
