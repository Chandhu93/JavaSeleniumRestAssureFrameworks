package sampleProgramsString;

import java.util.Arrays;

public class AnagramString {

	public static void main(String[] args) {
		String s1="dog";
		String s2="god";
		if (s1.length()==s2.length()) {
			char [] arr=s1.toCharArray();
			char [] abb=s2.toCharArray();
			Arrays.sort(abb);
			Arrays.sort(arr);
			String s3=new String (abb);
			String s4=new String (arr);
			if(s3.equals(s4)) {
				System.out.println("The Given Strings Are Anagram");
			}
			else {
				System.out.println("The Given Strings Are not Anagram");
			}
	
		}
		else {
			System.out.println("The Strings are not Anagram");
		}
	}

}
