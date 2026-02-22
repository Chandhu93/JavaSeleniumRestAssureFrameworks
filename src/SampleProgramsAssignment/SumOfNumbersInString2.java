package SampleProgramsAssignment;

public class SumOfNumbersInString2 
{
public static void main(String[] args) 
{
	String s="a1b34%c5";
//	SampleString num="";
	int sum=0;
	for(int i=0;i<s.length();i++)
	{
		char ch = s.charAt(i);
		if(ch>=48 && ch<=57)
		{
			sum=sum+ch-48;
		}
	}
	System.out.println(sum);
	
//	for(int i=0;i<s.length();i++)
//	{
//		char ch = s.charAt(i);
//		if(ch>=48 && ch<=57)
//		{
//			num=num+ch;
//		}
//	}
//	for(int i=0;i<num.length();i++)
//	{
//	    sum=sum+num.charAt(i)-48;
//	}
//	System.out.println(sum);
//	int n = Integer.parseInt(num);
//	while(n!=0)
//	{
//		int rem = n%10;
//		sum=sum+rem;
//		n=n/10;
//	}
//	System.out.println(sum);
	
	
	
}

//try another way
	
}
