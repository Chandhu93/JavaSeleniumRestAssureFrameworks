package SampleProgramsAssignment;

import java.util.Arrays;
import java.util.List;

public class FetchDuplicateWordInASentence 
{
	public static void main(String[] args) 
	{
		String s="My name name is my Dashrath";
		String[] arr = s.toLowerCase().split(" ");
		List<String> l=Arrays.asList(arr);
		//System.out.println(l.size());
		for(int i=0;i<l.size();i++)
		{
			String word = l.get(i);
			if(l.indexOf(word)!=l.lastIndexOf(word) && i==l.indexOf(word))
			{
				System.out.print(word+" ");
			}
		}
	}
}
