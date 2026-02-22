package SampleProgramsAssignment;

public class PrintUniqueSentence 
{
public static void main(String[] args) 
{
	String s="I am Luffy I am ";
	String[] srt = s.split(" ");
	for(int i=0;i<srt.length;i++)
	{
		if(s.indexOf(srt[i])==s.lastIndexOf(srt[i]))
		{
			System.out.println(srt[i]+" ");
		}
	}
}
}
