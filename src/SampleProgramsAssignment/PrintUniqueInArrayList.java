package SampleProgramsAssignment;

import java.util.ArrayList;

public class PrintUniqueInArrayList 
{
public static void main(String[] args) 
{
	ArrayList<Integer> l=new ArrayList<Integer>();
	l.add(1);
	l.add(2);
	l.add(3);
	l.add(2);
	l.add(3);
	for(int i=0;i<l.size();i++)
	{
		if(l.indexOf(l.get(i))==l.lastIndexOf(l.get(i)))
		{
			System.out.println(l.get(i));
		}
	}
}
}
