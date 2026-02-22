package programsStringSentence;

public class InitialCharacterToUpperCaseWithoutInbuilt {

	public static void main(String[] args) {
		String s= "my name is king";
		String[] s1= s.split(" ");
		String out="";
		
		for(int i=0; i<s1.length; i++) {
			String w = s1[i];
			for(int j=0; j<w.length();j++) {
				if(j==0 && w.charAt(j) >='a'  && w.charAt(j) <='z') 
					out+=  (char)(w.charAt(j)-32); 
				else
					out+= w.charAt(j);
			}
			if(i< s.length()-1) out += " ";
		}
		System.out.print(out);
	}

}
