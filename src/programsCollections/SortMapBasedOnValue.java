package programsCollections;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map.Entry;

public class SortMapBasedOnValue {

	public static void main(String[] args) {
		HashMap<String, Integer> map = new HashMap<>();
		map.put("E", 5);
		map.put("A", 1);
		map.put("C", 3);
		map.put("D", 4);
		map.put("B", 2);
		
		String[] a = new String[map.size()];
		for(Entry<String, Integer> ele : map.entrySet()) {
			a[ele.getValue()-1] = ele.getKey();  //here based on the value the SampleString[] index is set
												// getValue()-1 =3 and Hi is added to string[] in 4 position
		}
		System.out.println(Arrays.toString(a));
	}

}
