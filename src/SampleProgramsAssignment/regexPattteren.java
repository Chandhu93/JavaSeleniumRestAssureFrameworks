package SampleProgramsAssignment;

public class regexPattteren {

	public static void main(String[] args) {
		String s="a21b*&^3c4";
		StringBuilder chracter=new StringBuilder();
		StringBuilder interger=new StringBuilder();
		StringBuilder sp=new StringBuilder();
		for(char ch:s.toCharArray()) {
			if(String.valueOf(ch).matches("([^A-Za-z0-9])")) {
				chracter.append(ch);
//			}else if(SampleString.valueOf(ch).matches("\\d+")) {
//				interger.append(ch);
//			}else {
//				sp.append(ch);
//			}
		}
		System.out.println(chracter);
		System.out.println(interger);
		System.out.println(sp);

	}

	}}
