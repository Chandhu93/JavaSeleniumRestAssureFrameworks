package sampleProgramsString;

public class CountDuplicate {

	public static void main(String[] args) {
		  String str = "dashrath";
	        for (int i = 0; i < str.length(); i++) {
	            char ch = str.charAt(i);
	            int count = 0;

	            // Skip already checked characters
	            if (str.indexOf(ch) != i)
	                continue;

	            // Count occurrences
	            for (int j = 0; j < str.length(); j++) {
	                if (ch == str.charAt(j)) {
	                    count++;
	                }
	            }

	            if (count > 1) {
	                System.out.println(ch + " : " + count);
	            }
	        }
	    }
	}



