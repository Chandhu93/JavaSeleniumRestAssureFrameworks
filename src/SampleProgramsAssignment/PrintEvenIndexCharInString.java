package SampleProgramsAssignment;

public class PrintEvenIndexCharInString {

	public static void main(String[] args) {
		String s="My name is khan";
		String[] str = s.split(" ");
		for(String word:str) {
			for(int i=0;i<word.length();i++) {
				if(i%2==0) {
					System.out.print(word.charAt(i)+" ");
				}
				
			}
			//System.out.print(" ");
		}
	}

}
