package sampleProgramsHomeWork;

public class AvgEvenIndexArray {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4,5,6};
		float sum=0;
		float no=0;
		for(int i=0;i<arr.length;i++) {
			if(i%2==0) {
				sum=sum+arr[i];
				no++;
			}
		}
System.out.println(sum/no);
	}

}
