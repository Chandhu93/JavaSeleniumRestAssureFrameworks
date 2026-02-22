package programsArrays;

import java.util.ArrayList;

public class MoveDuplicatedElementNextToFirstOccurance {
	public static void main(String[] args) {
		
		int[] a= {1, 2, 3, 4, 5, 3, 5, 7};
		
		ArrayList<Integer> al = new ArrayList<Integer>();
		for(int i: a) {
			al.add(i);
		}
		
		for(int i=0; i<al.size(); i++) {
			int cur = al.get(i);
			
			for(int j=i+1; j<al.size(); j++) {
				if(al.get(j)== cur) {
					al.remove(j);
					al.add(i+1, cur);
					j++;
				}
			}
		}
		System.out.println(al);
	}
}
