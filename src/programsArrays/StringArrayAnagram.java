package programsArrays;

import java.util.Arrays;

public class StringArrayAnagram {
	public static void main(String[] args) {
		String[] s={"eat", "ate", "tea", "but","rat"};

		for(int i=0; i<s.length;i++) {
			String w= s[i];
			boolean anagram=false;
			for(int j=1; j<s.length; j++) {
				String e=s[j];
				if(i==j) continue;
				char[] c1= w.toLowerCase().toCharArray();
				char[] c2=e.toLowerCase().toCharArray();
				Arrays.sort(c1);
				Arrays.sort(c2);
				if(Arrays.equals(c1, c2)) {
					anagram=true;
					break;
				}
			}
			if(anagram) System.out.println(w);
		}
	}
}
