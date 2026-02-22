package programsString;

public class SwapTwoStringWithoutThirdVariable {

	public static void main(String[] args) {
		
		String s1 = "Apple";
		String s2= "Mango";
		int len = s1.length();
		
		s1= s1+s2;
		s2= s1.substring(0, len);
		s1= s1.substring(s2.length());
		
		System.out.println("After Swapping");
		System.out.println("s1: "+s1);
		System.out.println("s2: "+s2);
		
	}

}
