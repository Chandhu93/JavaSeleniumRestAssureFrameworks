package sampleProgramsString;

public class AllPossibleSubstringWithMentionLenght {

	public static void main(String[] args) {
		String s = "Dashrath";
		for (int i = 0; i < s.length(); i++) {
			for (int j = i + 1; j <= s.length(); j++) {
				if (s.substring(i, j).length() > 6) {
					System.out.print(s.substring(i, j) + " ");
				}
			}
		}
	}

}
