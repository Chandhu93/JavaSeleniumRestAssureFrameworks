package programsCodes;

public class StringRotationWithoutArray {
	public static void main(String[] args) {
		String s= "Python";
	     for(int i=1; i<4; i++) {
	          String s1=s.substring(0, i);
	          String s2 = s.substring(i);
	          System.out.println(s2+s1);
	    }
	}
}
