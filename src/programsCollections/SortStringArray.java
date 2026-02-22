package programsCollections;

import java.util.Arrays;

public class SortStringArray {

	public static void main(String[] args) {

		String [] str = {"Java", "Api", "Sql", "Selenium", "RestAssure", "Manaul"};

		for(int i=0; i<str.length; i++) {
			for(int j=0; j<str.length-i; j++) {  		// length-i-1 here last ele is already sorted  
				if(str[j].compareTo(str[j+1]) > 0) {
					String temp= str[j];
					str[j]= str[j+1];
					str[j+1]= temp;
				}
			}
		}
		System.out.println(Arrays.toString(str));
	}

}
