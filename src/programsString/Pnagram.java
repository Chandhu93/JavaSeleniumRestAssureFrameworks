package programsString;

import java.util.HashSet;
import java.util.Set;

public class Pnagram {

	public static void main(String[] args) {
		String s = "The quick brown fox jumps over the lazy dog";
		s =s.toLowerCase();  // use set.size() ==26

//		boolean isPanagram = true;
//		for(char ch='a'; ch<='z'; ch++) {
//		// indexOf() return index, If char is not present true then isPana = false
//			if(s.indexOf(ch) == -1){   
//				isPanagram = false;
//				break;
//			}
//		}
//		if(isPanagram)
//			System.out.println("The sentance of panagram");
//		else
//			System.out.println("Not a panagram");
//	}
		
		Set<Character> set = new HashSet<>();
		for(int i=0; i<s.length(); i++) {
			char c= s.charAt(i);
			if(Character.isAlphabetic(c)) {
				set.add(c);
			}
		}
		if(set.size() == 26)
			System.out.println("The sentance of panagram");
		else
			System.out.println("Not a panagram");
	}

}
