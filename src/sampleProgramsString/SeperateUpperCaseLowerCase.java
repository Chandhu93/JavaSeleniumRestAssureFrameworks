package sampleProgramsString;

public class SeperateUpperCaseLowerCase {

	public static void main(String[] args) {
		String s="aBcDEfbcdeF";
		String lowercase="";
		String upperCase="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='a'&& ch<='z') {
			lowercase+=ch;
			}else {
				upperCase+=ch;
			}
		}
			System.out.println(lowercase);	
			System.out.println(upperCase);
			

	}

}
