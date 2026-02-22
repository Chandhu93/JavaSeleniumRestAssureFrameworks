package SampleProgramsAssignment;

public class SumOfNumbersInString 
{
	    public static void main(String[] args) {
	        String s = "a2b3";
	        String rev = "";
	        
	        for (int i = 0; i < s.length(); i++) {
	            char ch = s.charAt(i);
	            
	            if (Character.isAlphabetic(ch)) {
	                rev = rev + ch;  // Add the alphabetic character to rev
	            } else {
	                int no = Integer.parseInt(String.valueOf(ch));  // Parse the number from the string
	                for (int j = 0; j < no; j++) {
	                    System.out.print(rev);  // Print the accumulated string 'rev' no times
	                }
	                rev = "";  // Reset rev to an empty string after processing a number
	            }
	        }
	}
}

