package sampleProgramsString;

public class ReverseWithoutReversingSpace {

	public static void main(String[] args) {
		String s = "My name is Ram";
		String s1 = s.replace(" ", "");
		System.out.println(s);
		System.out.println(s1);
		int index = s1.length() - 1;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == ' ') {
				System.out.print(" ");
			} else {
				System.out.print(s1.charAt(index--));
			}
		}

	}

}
