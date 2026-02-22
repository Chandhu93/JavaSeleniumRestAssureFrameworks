package programsString;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class PrintDuplicate {

	public static void main(String[] args) {
		
		String s= "aabbabactteeddio";
		LinkedHashMap<Character , Integer> hash = new LinkedHashMap<>() ;
		for(int i=0; i<s.length(); i++) {
			char ch = s.charAt(i);
			hash.put(ch, hash.getOrDefault(ch, 0)+1);
		}
		
		for(Entry<Character, Integer> ele : hash.entrySet()) {
			if(ele.getValue()>1) {
				System.out.println(ele.getKey()+" --> "+ele.getValue());
			}
		}
	}
}
