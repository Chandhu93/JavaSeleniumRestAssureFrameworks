package programsString;
public class RemoveConsecutiveUsingSubString {
	public static void main(String[] args) {
		String s="abccbap";
		for(int i=0; i<s.length()-1; i++) {
			// i=0; infinite loop scenario, where you keep checking i = 0 and never process other positions
			if(s.charAt(i)== s.charAt(i+1)) { 
				s=s.substring(0, i)+ s.substring(i+2);
				System.out.println(s+"-");
				i=-1;		// i=-1, here i++ then i=0 start from 0th index 
			}		  		// if i=0, iteration start from i=1, 0th position is not compared here 
		}
	}
}