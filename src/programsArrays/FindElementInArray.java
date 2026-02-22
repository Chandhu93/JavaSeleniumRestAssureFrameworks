package programsArrays;

import java.util.ArrayList;

public class FindElementInArray {

	public static void main(String[] args) {
		int[] a = {4, 7, 12, 2, 33, 44, 5, 76};
		int ele =44;
		ArrayList<Integer> al = new ArrayList<>();
		
		for(int i: a) {
			al.add(i);
		}
		
		int index = al.indexOf(ele);	// return index of element of present, else return -1;
		
		if(index != -1) System.out.println(ele+" present in index of "+index );
		else System.out.println("Element not found");
			
	}

}
