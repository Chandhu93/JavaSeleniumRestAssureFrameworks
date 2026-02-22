package programsString;

import java.util.Arrays;

public class Anagram1 {

	public static void main(String[] args) {

		String s1= "Read".toLowerCase().replaceAll(" ", "");
		String s2= "Dear".toLowerCase().replaceAll(" ", "");

		if(s1.length() == s2.length()) {

			char[] ch1=s1.toCharArray();
			char[] ch2=s2.toCharArray();

			Arrays.sort(ch1);
			Arrays.sort(ch2);

			if(Arrays.equals(ch1, ch2))
				System.out.println(s1+" and "+s2+" not Anagram");
			else
				System.out.println(s1+" and "+s2+" are not Anagram");
		}
		else
			System.out.println(s1+" and "+s2+" are not Anagram");
	}

}
