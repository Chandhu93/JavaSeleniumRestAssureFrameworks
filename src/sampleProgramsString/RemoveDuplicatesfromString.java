package sampleProgramsString;

import java.util.LinkedHashSet;

public class RemoveDuplicatesfromString {

	public static void main(String[] args) {
		String s="abbaabbddggff";
		LinkedHashSet<Character> hs=new LinkedHashSet<Character>();
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			hs.add(ch);
		}
		for(Character hw:hs) {
			
		
System.out.print(hw);
	}

}
}