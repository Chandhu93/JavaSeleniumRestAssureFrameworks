package programsPattern;

public class RightAngleTriangle {

	public static void main(String[] args) {
		
		int row = 5;
		
//		for(int i=1; i<=row; i++) {
//			for(int j=1; j<=i; j++) {
//				System.out.print("* ");
//			}
//			System.out.println();
//		}
		
		
		for(int i=1; i<=row; i++) {
			for(int j=1; j<=row; j++) {
				if(i >= j) {
					System.out.print("* ");
				}
				else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}

}
