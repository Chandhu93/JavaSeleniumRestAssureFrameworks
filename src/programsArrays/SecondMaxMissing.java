package programsArrays;

import java.util.ArrayList;
import java.util.Arrays;

public class SecondMaxMissing {

	public static void main(String[] args) {
		int[]a= {5,4,6,17,9,15};
		Arrays.sort(a);
		ArrayList<Integer> arr = new ArrayList<>();
		int missingNum=0;
		
		for(int i: a) {
			while(missingNum < i) {		
				arr.add(missingNum);	
				missingNum++;			//updating next instant missing number like missNum 1 to 2
			}
			missingNum= i+1;			// updating missingNum to 4, 3 is present in a[]
		}
		
		int secMaxMiss = arr.get(arr.size()-2); // use size() to print for other missing numbers 
		System.out.println(secMaxMiss);			// use get() to print minimum missing number 
		
	}

}
