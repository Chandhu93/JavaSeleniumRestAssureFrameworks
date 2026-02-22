package sampleProgramsHomeWork;

public class findthe2MinElement {

	public static void main(String[] args) {
		int [] arr= {2,3,4,3,2,34,0};
		int first=Integer.MAX_VALUE;
		int second=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(first>arr[i]) {
				second=first;
				first=arr[i];
			}
			if(second>arr[i] && arr[i]!=first) {
				second=arr[i];
			}
		}
		System.out.println(second);

	}

}
