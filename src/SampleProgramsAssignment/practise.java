package SampleProgramsAssignment;

public class practise {
	public static void main(String[] args) {
		String s = "Banglaore is a silicon city";
		String[] str = s.split(" ");
		String result = "";
		for (String word : str) {
			if (word.length() > 2) {
				int mid = word.length() / 2;
				String first = word.substring(0, mid - 1);
				int count = first.length();
				String middle = word.substring(mid - 1, word.length() - count);
				String last = word.substring(word.length() - count);
				String revMiddle = new StringBuilder(middle).reverse().toString();
				result = result + first + revMiddle + last + " ";
			} else {
				result = result + word + " ";
			}
		}
		System.out.println(result);
	}
}
