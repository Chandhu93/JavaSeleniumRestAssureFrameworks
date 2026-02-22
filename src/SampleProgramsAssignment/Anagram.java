package SampleProgramsAssignment;

import java.util.Arrays;

public class Anagram 
{
public static void main(String[] args) 
{
	String s1="cork";
	String s2="rock";
	if(s1.length()==s2.length())
	{
		char[] arr = s1.toCharArray();
		char[] abd = s2.toCharArray();
		
		Arrays.sort(arr);
		Arrays.sort(abd);
		
		String s3= new String(arr);
		String s4= new String(abd);
		
		if(s3.equals(s4))
		{
			System.out.println("It is an anagram");
		}
		else
		{
			System.out.println("It is not an anagram");
		}
	}
	else
	{
		System.out.println("It is not an anagram");
	}
}
}
