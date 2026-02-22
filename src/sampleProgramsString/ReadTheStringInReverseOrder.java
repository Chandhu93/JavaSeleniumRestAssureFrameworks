package sampleProgramsString;

public class ReadTheStringInReverseOrder {

	public static void main(String[] args) {
	String s="Welcome To Tp Office";
			String[] arr=s.split(" ");
			for(int i=arr.length-1;i>=0;i--) {
				System.out.print(arr[i]+" ");
			}

	}

}
