package programsString;

public class CheckStringIsRotated {

	public static void main(String[] args) {
		String s1 = "abcd";
		String s2 = "cda";
		String s= s1+s1;
		
		if(s.contains(s2)) {
	        System.out.println(s2 +" is a rotation of "+ s1);
	    }
	    else{
	        System.out.println(s2+ " not a rotation of "+ s1);
	    }
	}

}
