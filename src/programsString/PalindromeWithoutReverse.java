package programsString;

public class PalindromeWithoutReverse {

	public static void main(String[] args) {
		
		String s= "malayalam";
		boolean b= true;
		int index= s.length()-1;
		
		for(int i=0; i<s.length();i++) {
			if(s.charAt(i) != s.charAt(index--)) {
				b= false;
				break;
			}
		}
		if(b) System.out.println(s+" is a Palindrome");
		else System.out.println(s+" is not a Palindrome");
	}

}
