package programsArrays;

import java.util.ArrayList;

public class MultiplyConsecutiveElements {

	public static void main(String[] args) {
		
		int[] a= {1,2,3,4,5,6};
		ArrayList<Integer> al = new ArrayList<>();
		for(int i=0; i<a.length; i=i+2) {
			if(i+1 < a.length)
			al.add(a[i]*a[i+1]);
		}
		System.out.println(al);
	}
}
