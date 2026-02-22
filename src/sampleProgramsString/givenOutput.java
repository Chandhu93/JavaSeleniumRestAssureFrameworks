package sampleProgramsString;

public class givenOutput {
	
	//input=aaaAA#bbB-cCCC$dD
	//output=5a3b4c2d

	public static void main(String[] args) {
		String s="aaaAA#bbB-cCCC$dD";
		String s1=s.toLowerCase();
		for(int i=0;i<s1.length();i++) {
			if(Character.isAlphabetic(i)) {
				for (int j=0;j<s1.length();j++){
					boolean dup=false;
					for(int k=0;k<j;k++) {
						if(s1.charAt(j)==s1.charAt(k)) {
						dup=true;
						break;
						}
					}
					if(!dup) {
						int count=0;
						for(int k=0;k<s1.length();k++) {
							if(s1.charAt(j)==s1.charAt(k)) {
								count++;
							}
						}
						System.out.println(count+""+s1.charAt(i));
					}
				}
			}
		}

	}

}
