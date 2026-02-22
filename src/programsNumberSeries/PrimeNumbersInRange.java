package programsNumberSeries;

public class PrimeNumbersInRange {

	public static void main(String[] args) {
		int range = 50;
		for(int i=2; i<range; i++) {
			boolean prime = true;
			for(int j=2; j<=i/2; j++) {
				if(i%j==0) {
					prime = false;
					break;
				}
			}
			if(prime) System.out.print(i+" "); 
		}
	}

}
