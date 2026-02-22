package SampleProgramsAssignment;

public class practise5 {

	public static void main(String[] args) {
		String input = "I am beautiful";
        String [] str=input.split(" ");
        String s2="";
        int count=1;
        for(String s1:str) {
        	for(int i=0;i<s1.length();i++) {
        		if(s1.contains("a")) {
        		              s2 = s1.replaceAll("a","@");
        		             count++;
        		}
        		else {
        			s2=s1+s2;
        			
        		}
    
        	}
        	System.out.println(s2);
        	
        }
        
        System.out.println(count);
    
        }
        

	}

