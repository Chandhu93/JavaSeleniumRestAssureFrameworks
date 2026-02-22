package programsCodes;

import java.util.Arrays;

public class BubbleSortOrShiftZeroToOneEnd {

	public static void main(String[] args) {
		int[] a= {3,4,8,0,0,9,7,1};
		for(int i=0; i<a.length; i++) {
			for(int j=i+1; j<a.length; j++) { // a[i] < a[j] the reverse sorting
				if(a[i] > a[j]) {
					int temp= a[i];
					a[i]= a[j];
					a[j]= temp;
				}
			}
		}
		System.out.println(Arrays.toString(a));
	}

}
