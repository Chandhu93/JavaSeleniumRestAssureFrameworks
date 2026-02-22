package programsDimensionalArray;


public class MakeRowZeros {
	public static void main(String[] args) {
		
		int[][] a= {{1,0,0,1},   
					{1,1,1,1}, 		
					{1,1,1,0}, 				
					{1,1,1,1}
				   };
		
		for(int i=0; i<a.length; i++) {
			for(int j=0; j<a.length; j++) {
				
				if(a[i][j]==0) {
					for(int k=0; k<a[i].length; i++) {
						a[i][k]=0;
					}
					break;
				}
			}
			
		}
	}

}
