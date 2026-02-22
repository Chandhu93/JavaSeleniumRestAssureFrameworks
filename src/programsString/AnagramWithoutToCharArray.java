package programsString;

public class AnagramWithoutToCharArray {

	public static void main(String[] args) {
		String s1= "Eat".toLowerCase().replaceAll(" ", "");
		String s2= "Ate".toLowerCase().replaceAll(" ", "");

		if(s1.length() == s2.length()) {

			int[] count = new int[26];
			
			for(int i=0; i<s1.length(); i++) {
				
				//System.out.println(s1.charAt(i));
				count[s1.charAt(i) - 'a' ]++;	// Increasing the count and index is type casted into char
				//System.out.println(s2.charAt(i));
				count[s2.charAt(i) - 'a' ]--; 	// if the char is not present the count will be -ve
												// if present count will be reduced
				
			}
				
			for(int i : count) {
				if(i == 0) {
					System.out.println(s1+", "+s2+" is a Anagram");
					return;
				}
				else {
					System.out.println(s1+", "+s2+" is a Anagram");
					return;
				}
			}
		}
		else {
			System.out.println(s1+", "+s2+" is a Anagram");
		}

	}

}
