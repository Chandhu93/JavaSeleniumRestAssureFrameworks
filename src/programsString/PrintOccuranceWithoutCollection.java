package programsString;

public class PrintOccuranceWithoutCollection {

	public static void main(String[] args) {

		String s= "Brace for an Explosion";
		char[] c= s.toCharArray();

		boolean[] b= new boolean[c.length];

		for(int i=0; i<c.length; i++) {
			int count=0;
			if(!b[i]) {
				for(int j=i+1; j<c.length; j++) {
					if(c[i]==c[j]) {
						count++;
						b[j]=false;
					}

				}
			}
			if(count >= 1) System.out.print(c[i]);	

		}


		//		int[] count= new int[127];
		//		
		//		for(int i=0; i<s.length();i++) { //here index is taken as ascii value and count as int in the array
		//			char c= s.charAt(i);
		//			count[c]++;
		//		}
		//		
		//		for(int i=0; i<127;i++) {
		//			if(count[i]>=1)
		//				System.out.println((char)i+" --> "+count[i]); // (char)i converting index into asci character
		//		}
	}
}
