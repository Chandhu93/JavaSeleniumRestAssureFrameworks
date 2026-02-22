package sampleProgramsString;

public class PrintNoAlphaSpecial {

	public static void main(String[] args) {
		String s="java123#$45is&&programming6789^language";
		String Alpha="";
		String no="";
		String sp="";
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='a' && ch<='z') {
				Alpha+=ch+" ";
			}else if(ch>='0' && ch<='9') {
				no+=ch+" ";
			}else {
				sp+=ch+" ";
			}
				
		}
		System.out.println(Alpha);
		System.out.println(no);
		System.out.println(sp);
	}

}
