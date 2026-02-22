package programsPattern;

public class NumberPyramid {

	public static void main(String[] args) {
		int rows = 5;
		
		for(int i=1; i<=rows; i++) {
			
			//spaces (double space)
			for(int j=1; j<=rows - i; j++) {
				System.out.print("  ");		
			}
			
			// right angle triangle
			for(int k=1; k<=i; k++) {
				System.out.print(k+" ");
			}
		
			// reverse the 2nd loop, reverse right angle triangle
			for(int l= i-1; l>=1; l--) {
				System.out.print(l+" ");
			}
			System.out.println();
		}
	}
}
