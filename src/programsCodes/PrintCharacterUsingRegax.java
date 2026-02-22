package programsCodes;

public class PrintCharacterUsingRegax {

	public static void main(String[] args) {
		String s= "fg45gh#$%vb56";
		
		String apl= s.replaceAll("[^a-zA-Z]", ""); 	// ^ will not replace
		String num= s.replaceAll("[^0-9]", "");
		String spl = s.replaceAll("[a-zA-Z0-9]", ""); // all the aplha and num are replaced
		
		System.out.print(apl+" :: "+ num + " :: "+ spl);
	}

}
