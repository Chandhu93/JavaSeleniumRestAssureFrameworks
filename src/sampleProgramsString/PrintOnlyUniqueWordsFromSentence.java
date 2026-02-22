package sampleProgramsString;

import java.util.Arrays;
import java.util.List;

public class PrintOnlyUniqueWordsFromSentence {

	public static void main(String[] args) {
	String s="My My My Name is is khan Name";
	String [] s2=s.split(" ");
	List<String> Dup=Arrays.asList(s2);
	for(int i=0;i<s2.length;i++) {
		if(Dup.indexOf(Dup.get(i))==Dup.lastIndexOf(Dup.get(i))){
			System.out.print(" "+Dup.get(i));
		}
	}
	}

}
