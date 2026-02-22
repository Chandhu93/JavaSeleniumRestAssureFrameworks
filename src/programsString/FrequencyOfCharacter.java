package programsString;

public class FrequencyOfCharacter {

	public static void main(String[] args) {
		String s="Brace for an explosion";
		
		String res= "";
        for(int i=0; i<s.length(); i++) {
            char c= s.charAt(i);
            if(s.indexOf(c) == i && c!= ' ') {
                res += c;
            }
        }
        System.out.print(res);
        
  /*---------------------------------------------------------*/
        
//		int[] count= new int[127];
//		for(int i=0; i<s.length();i++) { //here index is taken as ascii value and count as int in the array
//			char c= s.charAt(i);
//			count[c]++;
//		}
//		
//		for(int i=0; i<127;i++) {				// == 1 unique , > 2 duplicate 
//			if(count[i]>0 && (char)i != ' ')  //  count[i] >=1 remove the repeated 
//				System.out.print((char)i);   // (char)i converting index into asci character
//		}
	
/*---------   ---------------------------------------------*/
        
//		char [] a = s.toCharArray();
//		boolean[] b = new boolean[a.length];
//
//		for(int i=0; i<a.length; i++) {
//			if(!b[i] && a[i] != ' '){ 	// remove space
//				int count=1;
//				for(int j=i+1; j<a.length; j++ ) {
//					if(a[i] == a[j] ) {
//						count++;
//						b[j]=true;
//					}
//				}
//			if(count >=1)			  // print the duplicated values 
//				System.out.print(a[i]);   // duplicate value is removed
//			}
//		}
		
		
		
	}

}
