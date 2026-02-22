package programsArrays;

import java.util.HashSet;

public class countVowelsInWord {

	public static void main(String[] args) {
		
		//count vowels in word but each vowel should be count as one i.e banana vowel=1    
		String[] a ={"apple", "banana", "mango", "orange"};
		
		for(String word: a) {
			HashSet<Character> set =  new HashSet<> ();
			
			for(int j=0; j<word.length(); j++) {
				char c= word.charAt(j);
				if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u') {
					set.add(c);
				}
			}
			System.out.println(word+" --> "+set.size());
			
		}
	}
	

}
