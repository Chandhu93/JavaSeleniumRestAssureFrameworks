package programsDimensionalArray;

public class AddDiagonalElements {

	public static void main(String[] args) {

		int[][]a= { {1,2,3},
					{1,0,0},
					{1,2,3}
				  };
		int primaryDig = 0;
		int secondoryDig = 0;
		for(int i=0; i<a.length; i++) {
			for(int j=0; j<a[i].length; j++) {
				
				if(i==j) {
					primaryDig += a[i][j];
				}
				else if (i+j == a.length-1) {
					secondoryDig += a[i][j];
				}
			}
		}
		System.out.println(primaryDig);
		System.out.println(secondoryDig);

	}
}
	