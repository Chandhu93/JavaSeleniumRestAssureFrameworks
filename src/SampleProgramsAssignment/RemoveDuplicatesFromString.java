package SampleProgramsAssignment;

import java.util.LinkedHashSet;

public class RemoveDuplicatesFromString 
{
public static void main(String[] args) 
{
	String s="aabbccdd";
	LinkedHashSet<Character> hs=new LinkedHashSet<Character>();
	for(int i=0;i<s.length();i++)
	{
		hs.add(s.charAt(i));
	}
	System.out.println(hs);
}
}
