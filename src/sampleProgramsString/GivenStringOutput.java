package sampleProgramsString;

public class GivenStringOutput {

	
	//input= jhonny jhonny yes papa;
	//output=thonny thonny yes nana
	public static void main(String[] args) {
		String s1="jhonny jhonny yes papa";
	String output = s1.replace("jh", "th").replace("pa", "na");
	System.out.println(output);
	

	}

}
