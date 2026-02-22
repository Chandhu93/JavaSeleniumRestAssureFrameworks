package sampleProgramsHomeWork;

public class MaxFirstHalf {

	public static void main(String[] args) {
		int [] arr= {-1,2,3,0,4,5,5,6,7,8};
		int max=Integer.MIN_VALUE;
		int length=arr.length/2;
		for(int i=0;i<length;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
			
		}
System.out.println(max);

	}

}
