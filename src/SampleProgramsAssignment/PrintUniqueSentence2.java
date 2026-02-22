package SampleProgramsAssignment;

import java.util.LinkedHashSet;

public class PrintUniqueSentence2 
{
public static void main(String[] args) 
{
	String s="I am Luffy I am ";
	String[] srt = s.split(" ");
	LinkedHashSet<String> hs=new LinkedHashSet<String>(); 
	for(int i=0;i<srt.length;i++)
	{
		hs.add(srt[i]);
	}
	System.out.println(hs);
}
}
