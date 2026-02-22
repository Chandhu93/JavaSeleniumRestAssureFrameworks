package sampleProgramsHomeWork;

public class GivenOutput {
	
	//Input=ab$c%d12!z
	//ouput=zd$c%b12!a

	public static void main(String[] args) {
		String s="ab$c%d12!z";
		String s1=s.replaceAll("[^a-z]", "");
		int index=s1.length()-1;
		for(int i=0;i<s.length();i++){
			char ch=s.charAt(i);
			if(ch>='a' && ch<='z') {
				System.out.print(s1.charAt(index--));
			}
			else {
				System.out.print(s.charAt(i));
			}
		}
		
	}
		}