package SampleProgramsAssignment;

public class SubstringLength3Palindrome 
{
	public static void main(String[] args) 
	{
		String s="mommommommom";
		for(int i=0;i<s.length();i++)
		{
			for(int j=i+1;j<s.length();j++)
			{
				if(s.substring(i, j).length()>=3)
				{
					String s1 = s.substring(i, j);
					String sb=new StringBuilder(s1).reverse().toString();
					if(sb.equals(s1))
					{
						System.out.println(s.substring(i, j));
					}
					
				}
			}
		}
	}
}
