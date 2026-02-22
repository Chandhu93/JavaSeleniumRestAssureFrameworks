package SampleProgramsAssignment;

import java.util.LinkedHashMap;

public class OccuranceOfElementsInArray {
		public static void main(String[] args) {
			int[] s= {2,4,3,5,4,3,4,2,5,6,8};
			LinkedHashMap<Integer, Integer> hs=new LinkedHashMap<Integer, Integer>();
			for(int i=0;i<s.length;i++) {
				int ch=s[i];
				if(hs.containsKey(ch)) {
					hs.put(ch, hs.get(ch)+1);
				}else {
					hs.put(ch, 1);
				}
			}
	System.out.println(hs);

	}

}
