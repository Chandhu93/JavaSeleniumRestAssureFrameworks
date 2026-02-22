package SampleProgramsAssignment;

import java.util.LinkedHashMap;

public class OccuranceSentence 
{
public static void main(String[] args) 
{
	String s="I am luffy I am luffy luffy";
	String[] str = s.split(" ");
	LinkedHashMap<String, Integer> hs=new LinkedHashMap<String, Integer>();
	for(int i=0;i<str.length;i++)
	{
		if(hs.containsKey(str[i]))
		{
			hs.put(str[i], hs.get(str[i])+1);
		}
		else
		{
			hs.put(str[i], 1);
		}
	}
	System.out.println(hs);
}
}
