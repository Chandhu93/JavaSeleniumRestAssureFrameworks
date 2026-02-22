package programHackerRankString;

public class SubStringOrder {

	public static void main(String[] args) {
		
		String s= "welcometojava";
		int k = 3;
        String small = s.substring(0,k);
        String large = s.substring(0,k);
        
        for (int i = 0; i <= s.length() - k; i++) {
            String sub = s.substring(i, i + k);
            System.out.println(sub);
            if (sub.compareTo(small) < 0) {
                small = sub;
            }
            if (sub.compareTo(large) > 0) {
                large = sub;
            }
        }
        System.out.println(small+"-s");
        System.out.println(large+"-l");

	}

}
