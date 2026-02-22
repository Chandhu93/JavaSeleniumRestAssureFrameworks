package SampleProgramsAssignment;

import java.util.Arrays;
import java.util.List;

public class FetchUniqueWordInSentence 
{
public static void main(String[] args) 
{
	String s="My name Name is my Dashrath";
	String[] arr = s.toLowerCase().split(" ");
	List<String> l=Arrays.asList(arr);
	//System.out.println(l.size());
	for(int i=0;i<l.size();i++)
	{
		String temp = l.get(i);
		if(l.indexOf(temp)==l.lastIndexOf(temp))
		{
			System.out.print(temp+" ");
		}
	}
}
}
