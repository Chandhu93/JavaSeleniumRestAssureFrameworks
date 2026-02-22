package programsArrays;

import java.util.*;

public class MergeArrayAndSortSplitOrder {

	public static void main(String[] args) {
		int[] a = {1,4,7,8};
		int[] b = {2,3,5};
		
		int len = Math.max(a.length, b.length);
		TreeSet<Integer> set = new TreeSet<Integer>();
		for(int i=0; i<len; i++) {
			if(i<a.length) set.add(a[i]);
			if(i<b.length) set.add(b[i]);
		}
		System.out.println(set);
		int j=0;
		for(int num: set) {
			if(j<a.length) 	a[j++]= num;
			// Increasing j++ and sub with a.length for b indexing
			else 			b[j++ -a.length]= num;  
		}
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));	
		
//		int[] c = new int[a.length+b.length];
//		for(int i=0; i<c.length; i++) {
//			if(i<a.length) c[i] =a[i];
//			else c[i] = b[i-a.length];
//		}
//		Arrays.sort(c);
//		System.out.println(Arrays.toString(c));
//		for(int i=0; i<c.length; i++) {
//			if(i<a.length) a[i] = c[i];
//			else  		b[i-a.length]= c[i];
//		}
//		System.out.println(Arrays.toString(a));
//		System.out.println(Arrays.toString(b));
	}

}
