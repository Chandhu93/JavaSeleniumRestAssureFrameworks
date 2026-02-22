package programsCodes;

public class CountWordInString {

	public static void main(String[] args) {
		String s= "javaseleniumjavaapirestassurepostmanjava";
		
		String word= "java";
		int len= word.length();
		int count=0;
		for(int i=0; i <= s.length()- len; i++) {
			String req= s.substring(i, i+len);
			if(req.equals(word)) {
				count++;
			}
		}
		System.out.println(word+" --> "+ count);
	}

}
