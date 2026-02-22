package sampleProgramsHomeWork;

public class AvgOddIndexArray {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4,5};
		float sum=0;
		float no=0;
		for(int i=0;i<arr.length;i++) {
			if(i%2==1) {
				sum=sum+arr[i];
				no++;
			}
		}
System.out.println(sum/no);

	}

}
