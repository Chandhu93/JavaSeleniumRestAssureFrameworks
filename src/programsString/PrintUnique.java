package programsString;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class PrintUnique {

	public static void main(String[] args) {

		String s= "aabbabacaasseefgghhiip";
		LinkedHashMap<Character , Integer> hmap = new LinkedHashMap<>() ;
		for(int i=0; i<s.length(); i++) {

			char ch = s.charAt(i);
			if(hmap.containsKey(ch))
				hmap.put(ch, hmap.get(ch)+1);
			else 
				hmap.put(ch,1); 
		}
		for(Entry<Character, Integer> ele : hmap.entrySet()) {
			if(ele.getValue()==1)
				System.out.println(ele.getKey());
		}
	}
}

