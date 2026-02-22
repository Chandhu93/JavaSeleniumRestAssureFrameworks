package SampleProgramsAssignment;

import java.util.LinkedHashSet;

public class RemoveDuplicateInASentence 
{
public static void main(String[] args) 
{
	String s="I am Dashrath Dashrath";
	String[] srt = s.split(" ");
	LinkedHashSet<String> hs=new LinkedHashSet<String>();
	for(int i=0;i<srt.length;i++)
	{
		hs.add(srt[i]);
	}
	for(String hd:hs)
	System.out.print(hd+" ");
}
}
