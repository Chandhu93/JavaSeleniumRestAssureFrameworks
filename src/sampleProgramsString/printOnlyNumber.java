package sampleProgramsString;

public class printOnlyNumber {

	public static void main(String[] args) {
		String s="24356fg345";
		int sum=0;
		
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			//int asc=(int)ch;
			if(ch>=48 && ch<=57) {
			//if(Character.isDigit(ch)) {
				System.out.print(ch);
				
				int num = Character.getNumericValue(ch);
				if(num % 2!=0) {
					sum=sum+num;
					
				}
			}
			
		}
		System.out.println();
		System.out.println(sum);

	}

}
