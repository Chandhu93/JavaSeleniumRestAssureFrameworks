package programHackerRankString;

import java.util.Arrays;

public class SplitWithRegexFunction {
	public static void main(String[] args) {
String s= "Java123@Code#2026! Pyth.,on Java*,script";
        
        String[] a  = s.split("[^a-zA-z]");
        String[] b= s.split("[^a-zA-Z]+");
        
        // Consider all the character and separates 
        System.out.println(Arrays.toString(a));
        
        // Only consider characters continuous
        System.out.println(Arrays.toString(b));
	}
}
