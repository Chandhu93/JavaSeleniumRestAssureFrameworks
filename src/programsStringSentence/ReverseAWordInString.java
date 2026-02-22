package programsStringSentence;

public class ReverseAWordInString {

	public static void main(String[] args) {
		String s= "Java is programming langauge";
		String[] str = s.split(" ");
		String out="";
		
		for(int i=0; i<str.length;  i++) {
			String rev="";
			for(int j= str[i].length()-1; j>=0; j--) {
				rev+= str[i].charAt(j);
			}
			out+=rev+" ";
		}
		System.out.println(out.trim());
		
		
	}

}
