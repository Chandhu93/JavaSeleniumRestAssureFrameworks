package SampleProgramsAssignment;

import java.util.Scanner;

public class OccuranceOfWordsWithIndex {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Sentence");
		String s=scan.nextLine();
		String [] str=s.split(" ");
		boolean [] visited=new boolean[str.length];
		for(int i=0;i<str.length;i++) {
			if(visited[i]) continue;
			int count=1;
			String index=i+" ";
			for(int j=i+1;j<str.length;j++) {
				if(str[i].equals(str[j])) {
					count++;
					index=index+j+" ";
					visited[j]=true;
				}
			}
			System.out.println(str[i]+" has occured "+count+" times at the indexes "+index);
		}
		scan.close();
	}

}
