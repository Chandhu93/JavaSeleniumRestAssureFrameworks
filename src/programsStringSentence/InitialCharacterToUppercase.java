package programsStringSentence;

public class InitialCharacterToUppercase {
	public static void main(String[] args) {
		
		String s = "Markandeya is once on a generation geninus, there won't another like him";
		String[] str= s.split(" ");
		for(String word: str) {
			
			System.out.print(Character.toUpperCase(word.charAt(0))+word.substring(1)+" ");
		}
	}
}
