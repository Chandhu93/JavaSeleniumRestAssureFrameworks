package programsDimensionalArray;

public class PrintDiagonalElements {

	public static void main(String[] args) {
		int[][]a= { {1,2,3},
				{1,2,0},
				{1,2,3}
				};
		
		for(int i=0; i<a.length; i++) {
			
			for(int j=0; j<a[i].length; j++) {
				
	// i==j from left to right (primary) //  i+j == a.length-1 --> right to left bottom (secondary)
				if(i == j || i+j == a.length-1) {
					System.out.print(a[i][j]);
				}
				else {
				System.out.print(" ");	
				}
			}
			System.out.println();
		}
	}

}
