package JavaConcept;

public class StringImmutableExample {

	public static void main(String[] args) {
		
		String org = "Hello";
		System.out.println(org+" World"); 
		// concat() can use only b/w 2 string, + can use b/e string and other data-type
		
		// Org is immutable because when org is concat with other string new object is created
		System.out.println(org);
		
		StringBuilder sb = new StringBuilder("Hlo");
		System.out.println(sb.append(" World"));
		System.out.println(sb);
		
	}

}
