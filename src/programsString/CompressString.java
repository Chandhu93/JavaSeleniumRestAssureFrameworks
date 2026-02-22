package programsString;

public class CompressString {

	public static void main(String[] args) {
		
		String s ="aabbbabacd";
		int count =1;
		for(int i=0; i<s.length(); i++ ) {	
			// can use i<s.length()-1 but the last character should print at last
			// i+1 < s.length() to avoid exception checking because we are using s.charAt(i+1)
			if(i+1 < s.length() && s.charAt(i)== s.charAt(i+1)) 
				count++;
			else {
				System.out.print(s.charAt(i)+""+count);
				count=1;
			}
		}
		
		// for(int i=0; i<s.length()-1; i++) {} //
	//System.out.print(s.charAt(s.length()-1)+""+count); // to print last character
	}
}
