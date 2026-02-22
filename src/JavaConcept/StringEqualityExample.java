package JavaConcept;

public class StringEqualityExample {

	public static void main(String[] args) {
		
		String s1 = "Hello";
		String s2 = "Hello";
		
		// use extra () when use are using s1==s2 along with string
		System.out.println("Comapared reference --> "+ (s1==s2));
		System.out.println("Comaparing the content --> "+s1.equals(s2));
		
		String s3 = new String("Hello");
		String s4 = new String("Hello");
		
		System.out.println("Comapared reference --> "+ (s3==s4));
		System.out.println("Comaparing the content --> "+s3.equals(s4));
		
	}

}
