package sampleProgramsHomeWork;

public class AverageValueofArray {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4};
		float sum=0;
	float no=arr.length;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		float avg=sum/no;
		System.out.println("the average is "+avg);

	}

}
