package programsNumberSeries;

public class CheckGivenIsLuckyNumber {

	public static void main(String[] args) {
		
		int n=98765;
		int sum =0;
		while (n > 9) {          // repeat until single digit
		    sum = 0;               // reset sum for each round
		    while (n > 0) {
		        sum  += n % 10;
		        n = n/	10;
		    }
		    n = sum;               // assign sum back to n
		}
		System.out.println(sum);
	}
	
}
