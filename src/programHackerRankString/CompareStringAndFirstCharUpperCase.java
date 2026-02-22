package programHackerRankString;

public class CompareStringAndFirstCharUpperCase {
	public static void main(String[] args) {
		String a= "hello";
		String b= "java";
		
		int len = a.length()+b.length();
		int ct = a.compareTo(b);
		a= a.substring(0,1)+ a.substring(1);
		b= b.substring(0,1)+ b.substring(1);

		System.out.println(len);
		if(ct < 0) System.out.println(ct+" No"); 
		else if(ct == 0) System.out.println(ct+" Equals");
		else if(ct > 0) System.out.println(ct+" Yes");
		System.out.println(a+" "+b);
		
	}
}
