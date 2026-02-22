package programsString;

import java.util.LinkedHashMap;

public class OccurenceOfChara {

	public static void main(String[] args) {

		String s= "aabbabac";
		LinkedHashMap<Character , Integer> hm = new LinkedHashMap<>() ;
		for(int i=0; i<s.length(); i++) {
			char c = s.charAt(i);
			hm.put(c, hm.getOrDefault(c, 0)+1);
		}
		System.out.println(hm);
	}
}
