package programsNumberSeries;

public class CheckGivenIsLuckyNumOfString {
	public static void main(String[] args) {
		String s = "234567";

//		// Start from the last digit
//		int result = s.charAt(s.length() - 1) - '0'; // Right to left
//		
//		// Move from second last to first
//		for (int i = s.length() - 2; i >= 0; i--) {  // i = lenght-2 second last position
//			int current = s.charAt(i) - '0';
//			result = current + result;
//
//			// Reduce to single digit if needed
//			if (result > 9) {
//				result = (result % 10) + (result / 10);
//			}
//		}
//		System.out.println(result); 
		
		int result = s.charAt(0)- '0'; // left to right
		for(int i=1; i<s.length(); i++) {   // i =1 from second position
			
			int c= s.charAt(i)- '0';
			result += c;
			if(result > 9) {
				result = (result % 10) + (result /10);
			}
		}
		System.out.println(result);
	}
}
