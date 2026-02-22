package programsNumberSeries;

public class ReverseInteger {

	public static void main(String[] args) {
		
		int n=4567;
		int rev=0;
		while(n>0) {
			int rem= n%10;
			rev=rev*10 + rem;
			//System.out.println(rev);
			n=n/10;
		}
		System.out.println(rev);
	}

}
