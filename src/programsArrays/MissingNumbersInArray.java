package programsArrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class MissingNumbersInArray {

	public static void main(String[] args) {
		int[] a= {5,6,9,3,0,13};
		
		TreeSet<Integer> ts = new TreeSet<Integer>();
		ArrayList<Integer> missing = new ArrayList<Integer>();
		
		for(int i : a) {
			ts.add(i);
		}
		
		System.out.println(ts);
		int last = ts.last(); 	// TreeSet --> (last(), first()) , TreeMap --> firstKey(), lastKey() 
		System.out.println(last);
		
		for(int i=0; i<=last; i++) {
			if(!ts.contains(i)) {
				missing.add(i);
			}
		}
		System.out.println(missing);
		
		if(!missing.isEmpty()) {			//Minimum missing number
			System.out.println("Miss "+ missing.get(0));
		}
		
		if(!missing.isEmpty()) {			// Max missing number
			System.out.println("Max "+ missing.get(missing.size()-1));
		}
		
		int n=3;
		if(!missing.isEmpty()) {			// Nth missing number
			System.out.println("Missing nth number: "+ missing.get(missing.size()-n));
		}
		
		
	}

}
