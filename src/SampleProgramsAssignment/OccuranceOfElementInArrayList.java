package SampleProgramsAssignment;

import java.util.Arrays;
import java.util.List;

public class OccuranceOfElementInArrayList {
		public static void main(String[] args) {
			Integer[] s = {2,1,2,1,3,4,2,3,4,1,4,3,5,6};
	        List<Integer> list = Arrays.asList(s);

	        for (int i = 0; i < list.size(); i++) {
	            if (list.indexOf(list.get(i)) == list.lastIndexOf(list.get(i))) {
	                System.out.print(list.get(i) + " ");
	            }
	        }
	    }
	}
