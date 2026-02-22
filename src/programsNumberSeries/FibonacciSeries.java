package programsNumberSeries;

public class FibonacciSeries {

	public static void main(String[] args) {
		int range = 10;
		int a =0;
		int b= 1;
		
		
		for(int i=0; i<range; i++) {
			System.out.print(a+" ");
			
			b=a+b;		// without 3rd variable
			a =b-a;
			
//			int c= a+b;
//			a=b;
//			b=c;
			
		}
	}

}
