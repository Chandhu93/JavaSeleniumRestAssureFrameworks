package SampleProgramsAssignment;

public class ReverseWordsInASentence 
{
public static void main(String[] args) 
{
	String s="welcome to tp office";
	String[] srt = s.split(" ");
	for(int i=srt.length-1;i>=0;i--)
	{
		System.out.print(srt[i]+" ");
	}
}
}
