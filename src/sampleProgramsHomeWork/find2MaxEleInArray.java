package sampleProgramsHomeWork;

public class find2MaxEleInArray {

	public static void main(String[] args) {
		int [] arr= {1,3,4,5,0};
		int min1=Integer.MIN_VALUE;
		int min2=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>min1) {
				min2=min1;
				 min1=arr[i];
			}else if(arr[i]>min2 && min1!=arr[i]) {
				min2=arr[i];
			}
		}
		System.out.println(min2);

	}

}
