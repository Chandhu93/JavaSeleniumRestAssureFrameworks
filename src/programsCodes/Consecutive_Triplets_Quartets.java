package programsCodes;

public class Consecutive_Triplets_Quartets {
	public static void main(String[] args) {
		int[] a= {1,1,1,2,2,2,2,3,3,3,3,2,5,6,3,3,3};
		int count=1;
		for(int i=0; i<a.length; i++) {
			if ( i+1 < a.length && a[i]==a[i+1]) {
				count++;
			}
			else {
				if(count ==3) 	System.out.println(a[i]+" is triple");
				else if(count ==4)	System.out.println(a[i]+" is an quradent");
				count = 1;    
			}
		}
	}
}


