package SampleProgramsAssignment;

import java.util.LinkedHashMap;

public class OccuranceOfWordsInSentence {
		public static void main(String[] args) {
			String s="My name My name is dashrath is dashrath dashrath";
			String[] str = s.split(" ");
			LinkedHashMap<String, Integer> hs=new LinkedHashMap<String,Integer>();
			for(int i=0;i<str.length-1;i++) {
				String ch=str[i];
				if(hs.containsKey(ch)) {
					hs.put(ch, hs.get(ch)+1);
				}else {
					hs.put(ch, 1);
				}
			}
	System.out.println(hs);

	}

}
