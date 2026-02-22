package programsString;

import java.util.ArrayList;
import java.util.Random;

public class BalancedString {
	public static void main(String[] args) {
		
		String s ="{()[]}";
		ArrayList<Character> list = new ArrayList<>();
		for(int i=0; i<s.length(); i++) {
			char c= s.charAt(i);
			
			if(list.size()>0 
					&& ((c ==')' && list.get(list.size()-1)=='(')
					||  (c ==']' && list.get(list.size()-1)=='[')
					||  (c =='}' && list.get(list.size()-1)=='{'))
			  ) 
			{
				list.remove(list.get(list.size()-1));
			} 
			else {
				list.add(c);
			}
		} 
		
		if(list.isEmpty())
			System.out.println(s+" is balanced");
		else
			System.out.println(s+" is not balanced");
	}
}





