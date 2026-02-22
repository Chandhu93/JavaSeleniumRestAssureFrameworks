package SampleProgramsAssignment;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

public class OccuranceArrayList 
{
public static void main(String[] args)
{
//	ArrayList<Integer> l=new ArrayList<Integer>();
//	l.add(1);
//	l.add(2);
//	l.add(1);
//	l.add(2);
//	l.add(3);
	
	Integer [] arr= {1,2,3,1,2,4};
	List<Integer> l = Arrays.asList(arr);
	LinkedHashMap<Integer, Integer> hs=new LinkedHashMap<Integer, Integer>();
	for(int i=0;i<l.size();i++)
	{
		if(hs.containsKey(l.get(i)))
		{
			hs.put(l.get(i), hs.get(l.get(i))+1);
		}
		else
		{
			hs.put(l.get(i), 1);
		}
	}
	System.out.println(hs);
	
	
	
	
//	int[] arr= {1,2,3,1,2,4};
//	ArrayList l=new ArrayList();
//	for(int i=0;i<arr.length;i++)
//	{
//		l.add(arr[i]);
//	}
//	//System.out.println(l);
//	LinkedHashMap<Integer, Integer> hs=new LinkedHashMap<Integer, Integer>();
//	for(int i=0;i<l.size();i++)
//	{
//		if(hs.containsKey(l.get(i)))
//		{
//			hs.put((Integer) l.get(i), hs.get(l.get(i))+1);
//		}
//		else
//		{
//			hs.put((Integer) l.get(i), 1);
//		}
//	}
//	System.out.println(hs);
}
}
