package programsString;

import java.util.HashMap;

class CountWordsInString {

	public static void main(String[] args) {
		String s= "hi how are you hi hello";
		String[] a= s.split(" ");
		
		boolean[] b= new boolean[a.length];
		for(int i=0; i<a.length;i++) {

			if(!(b[i])) {
				int count=0 ;

				for(int j=0; j<a.length; j++) {
					if(a[i].equals(a[j]) ) {
						count++;
						b[j]=true;
					}
				}
				System.out.println(a[i]+" --> "+ count);
			}
		}
//		
//		HashMap<SampleString, Integer> hs = new HashMap<SampleString, Integer>();
//		for(SampleString str: a) {
//			hs.put(str, hs.getOrDefault(str, 0)+1);
//		}
//		System.out.println(hs);
	}
		
}



