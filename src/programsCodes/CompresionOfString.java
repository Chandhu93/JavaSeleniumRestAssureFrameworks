package programsCodes;

public class CompresionOfString {

	public static void main(String[] args) {
		String s="abbaaacddttjjjb";
		int count=1;
		for(int i=0; i<s.length(); i++) {
			if(i+1 < s.length() && s.charAt(i) == s.charAt(i+1)) {
				count++;
			}
			else {
				System.out.print(s.charAt(i)+""+count);
				count=1;
			}
		}
				
//		for(int i=0; i<s.length(); i++) {
//			int count=1;
//			while(i<s.length()-1 && s.charAt(i)== s.charAt(i+1)) {
//				count++;
//				i++;
//			}
//			System.out.print(s.charAt(i)+""+count);
//		}
		
		
	}
}
