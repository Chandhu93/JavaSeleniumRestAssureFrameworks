package SampleProgramsAssignment;

public class practise1 {
public static void main(String[] args) {
	int [] arr= {1,2,3,2,1,4,3,4,5,6,1};
	boolean [] occur=new boolean[arr.length];
	for(int i=0;i<arr.length;i++) {
		if(occur[i]) continue;
		int count=1;
		for (int j = i+1; j < occur.length; j++) {
			if (arr[i]==arr[j]) {
				occur[j]=true;
				count++;
			}
		}
		
		System.out.println(arr[i]+"==>"+count);	
	}
}
}
