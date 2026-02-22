package programsDimensionalArray;

public class AddElementsInDimentionalArray {
	
	public static void main(String[] args) {
		
		int[][]a= { {1,2,3,4},
					{1,0,0,4},
					{1,2,3,0},
					{1,5,3,4}
					};
		for(int i=0; i<a.length; i++) {
			int sum=0;
			for(int j=0; j<a[i].length; j++) {
				sum += a[i][j];
			}
			System.out.println(sum);
		}
	}
}
