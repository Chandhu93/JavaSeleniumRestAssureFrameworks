package SampleProgramsAssignment;

public class practise3 {

	public static void main(String[] args) {
		int [][]a= {{2,3},{3,2}};
		int [][]b= {{1,2},{2,1}};
		if(a.length==b.length && a[0].length == b[0].length) {
			int c=Math.max(a.length, b.length);
			int [][] add=new int[c][c];
			for(int i=0;i<c;i++) {
				for(int j=0;j<c;j++) {
					add[i][j]=a[i][j]+b[i][j];
				}
			}
			for(int i=0;i<c;i++) {
				for(int j=0;j<c;j++) {
			System.out.print(add[i][j]+ " ");
				}
				System.out.println();
			}
		}
		else {
			System.out.println("Matrix sizes do not match. Addition not possible.");
		}
	}
}
