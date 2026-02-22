package sampleProgramsString;

public class ReverseTheFirstAndLastCharInEachWordInSentence {

	public static void main(String[] args) {
		String s="Bengluru is a clean city";
		String [] str=s.split(" ");
		for(int i=0;i<str.length;i++) {
			String s1=str[i];
			if(s1.length()>1) {
				char[] ch=s1.toCharArray();
				char temp=ch[0];
				ch[0]=ch[ch.length-1];
				ch[ch.length-1]=temp;
				str[i]=new String(ch);
				//System.out.println(Arrays.toString(ch));
			}
			
			
		}
		System.out.println(String.join(" ", str));

		}
	}
