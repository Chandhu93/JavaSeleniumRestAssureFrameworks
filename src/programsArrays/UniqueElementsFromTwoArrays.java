package programsArrays;

import java.util.LinkedHashMap;
import java.util.Map;

public class UniqueElementsFromTwoArrays {

	public static void main(String[] args) {
		int [] a = {9,8,7,6,5,4,3,2,1,0, 11,12};
		int[] b= {0,1,2,3,4,5,6,7,8,9}; 
		int max = Math.max(a.length, b.length);
		LinkedHashMap<Integer, Integer> map =  new LinkedHashMap<>();
	
		for(int i=0; i<max; i++) {
			if(i < a.length) map.put(a[i], map.getOrDefault(a[i], 0)+1);
			if(i<b.length) map.put(b[i], map.getOrDefault(b[i], 0)+1);
		}
		
		for(Map.Entry<Integer, Integer> ele : map.entrySet()) {
			if(ele.getValue() == 1)	 
				System.out.println(ele.getKey());
			
		}
	}

}
