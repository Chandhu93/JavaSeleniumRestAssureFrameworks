package programsArrays;

public class OccuranceOfEleInArray {

	public static void main(String[] args) {
		int[] a= {1,3,4,4,5,6,3};
		int max=a[0];
		for(int i=0; i<a.length;i++) {
			if(a[i]>max) max=a[i];
		}
		
		int[] count= new int[max+1];
		for(int i=0;i<a.length;i++) {
			count[a[i]]++;
		}
		for(int i=0; i<a.length; i++) {
			System.out.println(i+" --> "+count[i]);
		}
	}

}
