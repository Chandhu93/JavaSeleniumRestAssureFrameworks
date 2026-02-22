package sampleProgramsString;

import java.util.Arrays;
import java.util.List;

public class RemoveTheDuplicateWordsFromSentence {

	public static void main(String[] args) {
	String s="My My My Name is is khan Name";
	String [] s2=s.split(" ");
	List<String> Dup=Arrays.asList(s2);
	for(int i=0;i<s2.length;i++) {
		String word = Dup.get(i);
		if(Dup.indexOf(word)!=Dup.lastIndexOf(word)&& i==Dup.indexOf(word)){
			System.out.print(" "+word);
		}
	}
	}

}
