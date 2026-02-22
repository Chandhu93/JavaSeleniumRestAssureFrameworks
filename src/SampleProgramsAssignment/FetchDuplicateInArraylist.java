package SampleProgramsAssignment;

import java.util.ArrayList;

public class FetchDuplicateInArraylist 
{
public static void main(String[] args) 
{
	Integer [] arr= {1,2,3,2,1,3,4,5};
	ArrayList<Integer> l=new ArrayList<Integer>();
	for(int i=0;i<arr.length;i++) { 
	l.add(i);
	}
	for(int i=0;i<l.size();i++)
	{
		Integer no = l.get(i);
		if(l.indexOf(no)!=l.lastIndexOf(no) && i==l.indexOf(no))
		{
			System.out.println(no);
		}
	}
}
}
