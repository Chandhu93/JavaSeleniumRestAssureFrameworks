
package sampleProgramsString;

public class ReverseAllWordsInASentence {

	public static void main(String[] args) {
		String s="Welcome to tp office";
		String[] str=s.split(" ");
		for(int i=0;i<str.length;i++) { 
			String s1=str[i];
			StringBuilder sb=new StringBuilder(s1).reverse();
			System.out.print(sb+" ");
		}

	}

}
