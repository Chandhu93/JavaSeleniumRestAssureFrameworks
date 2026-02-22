package sampleProgramsHomeWork;

public class MinOddIndexArray {

	public static void main(String[] args) {
		int [] arr= {1,2,3,4};
		int min=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(i%2==1) {
				if(min>arr[i]) {
					min=arr[i];
				}
			}
		}
System.out.println(min);

	}

}
