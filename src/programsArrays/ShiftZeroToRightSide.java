package programsArrays;

import java.util.Arrays;

public class ShiftZeroToRightSide {
	public static void main(String[] args) {
		int[] a= {0,1,2,0,4,5,6,0,7,88};
		int[] b = new int[a.length];
		int index = 0;				// start index from left side
		for(int i =0; i<= a.length-1; i++) {
			if(a[i] !=0) {
				b[index++]= a[i];
			}
		}
		System.out.println(Arrays.toString(b));
		
	}

}
