package programsCodes;

import java.util.ArrayList;

public class PalindormeInStringArray {

	public static void main(String[] args) {
		String[] a= {"Madam", "racecar","apple", "banana","noon" };
		ArrayList<String> out= new ArrayList<>();
		for(String word: a) {
			String rev= new StringBuilder(word).reverse().toString();
			// Or use for loop to string
			if(word.equalsIgnoreCase(rev)) {
			out.add(word)	;
			}
		}
		System.out.println(out);
	}

}
