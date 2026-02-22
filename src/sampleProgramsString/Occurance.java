 package sampleProgramsString;

import java.util.LinkedHashMap;

public class Occurance {

	public static void main(String[] args) {
		String s="aabbadabbaajabba";
		LinkedHashMap<Character, Integer> hs=new LinkedHashMap<Character,Integer>();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(hs.containsKey(ch)) {
				hs.put(ch, hs.get(ch)+1);
			}else {
				hs.put(ch, 1);
			}
		}
System.out.println(hs);
	}

}
