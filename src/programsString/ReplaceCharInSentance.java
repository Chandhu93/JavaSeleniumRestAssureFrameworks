package programsString;

public class ReplaceCharInSentance {

	public static void main(String[] args) {
		String s= "Java is a Progaramming Langauge";
		s=s.toLowerCase();					// ^ not function 
		s=s.replaceAll("[aeiou]", "\\$"); // $ in regex is end of line
		System.out.println(s);
			
	}
}
