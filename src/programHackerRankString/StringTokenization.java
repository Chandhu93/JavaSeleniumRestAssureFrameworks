package programHackerRankString;


public class StringTokenization {

	public static void main(String[] args) {
		String s = "He is a very very good boy, isn't he?";
		
		s=s.trim();			// for empty string which is having spaces
		if(s.length()==0) {
			System.out.println(0);
			return;
		}
	
		//
		String[] tokens = s.split("[^a-zA-Z]+");  
		System.out.println(tokens.length);
		for(String token: tokens) {
			System.out.println(token);
		}
		
		
	}

}
