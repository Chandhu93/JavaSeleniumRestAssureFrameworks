package SampleProgramsAssignment;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class RemoveDuplicatesFromArrayWithIndex 
{
public static void main(String[] args) 
{
	int[] arr= {1,2,1,2,3,3,4,1};
	LinkedHashMap<Integer, ArrayList<Integer>> hs=new LinkedHashMap<Integer, ArrayList<Integer>>();
	for(int i=0;i<arr.length;i++) {
		if(hs.containsKey(arr[i])) {
			hs.get(arr[i]).add(i);
		}
		else {
			hs.put(arr[i], new ArrayList<Integer>());
		}
	}
		for(Entry<Integer, ArrayList<Integer>> map:hs.entrySet()) {
			if(map.getValue().size()>0) {
				System.out.println(map.getKey()+" "+map.getValue());
			}
		}
			
	}
}
