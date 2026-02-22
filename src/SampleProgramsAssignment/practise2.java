package SampleProgramsAssignment;

public class practise2 {
	public static void main(String[] args) {
		String s="mom was cooking";
		String [] str=s.split(" ");
		//SampleString output="";
		for(String word:str ) {
			int mid=word.length()/2;
			System.out.print(word.charAt(mid)+" ");
		}
		
	}

}
