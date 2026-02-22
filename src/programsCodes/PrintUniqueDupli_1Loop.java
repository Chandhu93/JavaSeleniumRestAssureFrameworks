package programsCodes;

public class PrintUniqueDupli_1Loop {

	public static void main(String[] args) {
		String s = "Online Java Compiler";
		
		for(int i=0; i<s.length(); i++) {
			char c= s.charAt(i);
//			if(s.indexOf(c) == s.lastIndexOf(c)) {	// Unique
//				System.out.print(c);
//			}
			if( s.indexOf(c) != s.lastIndexOf(c) && c !=' ') { // Duplicate
				System.out.print(c);
			}
		}
	}

}
