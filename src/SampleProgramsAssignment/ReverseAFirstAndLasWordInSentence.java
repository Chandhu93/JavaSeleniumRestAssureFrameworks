package SampleProgramsAssignment;

public class ReverseAFirstAndLasWordInSentence 
{
public static void main(String[] args)
{
	String s="welcome to tp office";
	String[] str = s.split(" ");
	String temp=str[0];
	str[0]=str[str.length-1];
	str[str.length-1]=temp;

	System.out.println(String.join(" ", str));
}
}
