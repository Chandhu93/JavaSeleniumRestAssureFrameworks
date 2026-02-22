package SampleProgramsAssignment;

import java.util.Arrays;
import java.util.TreeSet;

public class MinimumsUsingSort 
{
public static void main(String[] args) 
{
	int[] arr= {1,5,8,3,9,2,0,10,10,1};
	Arrays.sort(arr);
	TreeSet<Integer> ts=new TreeSet<Integer>();
	for(int i=0;i<arr.length;i++)
	{
		ts.add(arr[i]);
	}
	//System.out.println(ts);
	Integer[] a=new Integer[ts.size()];
	a=ts.toArray(a);
	
	int min=a[0];
	int smin=a[1];
	int tmin=a[2];
	System.out.println("First minimum "+min);
	System.out.println("Second minimum "+smin);
	System.out.println("Third minimum "+tmin);
}
}
