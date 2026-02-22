package programsCodes;

public class MaxMinPalindromeInStringArray {

	public static void main(String[] args) {
		String[] a= {"madam", "racecar","apple", "banana", "non","malayalam" };
		String max=null;
		String min=null;
		
		for(String word : a) {
			String rev="";
			
			for(int j=word.length()-1;j>=0;j--) { //SampleString rev= new StringBuilder(s).reverse().toString();
				rev= rev + word.charAt(j);
			}
			if(word.equals(rev) ) {
				if(max==null || word.length() > max.length()) max = word;
				if(min==null || word.length() < min.length()) min= word;
			}
		}
		System.out.println("Max Palindrome: "+ max);
		System.out.println("Min Palindrome: "+ min);	
	}

}







