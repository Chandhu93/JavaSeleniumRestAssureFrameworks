 package sampleProgramsString;

public class ConvertFirstLetterOfStringUppercase {

	public static void main(String[] args) {
		String s="qa job is the best job";
		String[] str=s.split(" ");
		for(int i=0;i<str.length;i++) {
			String S1=str[i];
			System.out.print(Character.toUpperCase(S1.charAt(0))+S1.substring(1)+" ");
		}

	}

}

