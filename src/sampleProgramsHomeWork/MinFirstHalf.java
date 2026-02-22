package sampleProgramsHomeWork;

public class MinFirstHalf {

	public static void main(String[] args) {
		int [] arr= {-1,2,3,0,4,5,5,6,7,8};
		int min=Integer.MAX_VALUE;
		int length=arr.length/2;
		for(int i=0;i<length;i++) {
			if(min>arr[i]) {
				min=arr[i];
			}
			
		}
System.out.println(min);
	}

}
