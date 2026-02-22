package programsDimensionalArray;

public class MakeZeroOfDimensionalArrayHavingZero {
	public static void main(String[] args) {

		// where the zero the row and column should be zero
		int[][] a= {{1,0,0,1},   // o/p { {0,0,0,0},
				{1,1,1,1}, 		//	{1,0,0,1},
				{1,1,1,0}, 		//  {0,0,0,0},		
				{1,1,1,1}};	    // {1,0,0,1}};

		int row = a.length;
		int[] mark = new int[row];

		for(int i=0; i<row; i++) {
			for(int j=0; j<a[i].length; j++) {
				if(a[i][j] == 0) {
					mark[i]=1;
					break;
				}
			}
		}

		for(int i=0; i<row; i++) {
			for(int j=0; j<a[i].length; j++) {
				if(mark[i]==1) {
					System.out.print("0 ");
				}
				else if(j==0) {
					System.out.print(a[i][j]+ " ");
				}
				else {
					System.out.print("0 ");
				}
			}
			System.out.println();
		}
	}	
}
