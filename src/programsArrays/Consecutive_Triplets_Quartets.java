package programsArrays;

public class Consecutive_Triplets_Quartets {

	public static void main(String[] args) {
		int[] a = {1,3,4,2,3,3,4,5,5,6,6,6,7,7,7}; 
		int count=1;

		for(int i=0; i<a.length; i++) {
			if ( i+1 < a.length && a[i]==a[i+1]) {
				count++;
			}
			else {
				if(count==2) System.out.println(a[i]+" is pair");
				else if(count ==3) 	System.out.println(a[i]+" is triple");
				else if(count ==4)	System.out.println(a[i]+" is an quradent");
				count = 1;    
			}


		}

	}
}