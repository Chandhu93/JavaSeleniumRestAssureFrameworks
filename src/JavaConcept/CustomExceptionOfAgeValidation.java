package JavaConcept;

class CustomException extends Exception{
	
	// here the msg is get stored in Throwable by Exception using constructor chaining	
	CustomException(String msg) {  // so we can access any where
		super(msg);					
	}
	
	static void validate(int age) throws CustomException{
		if(age < 18) {
			 throw new CustomException("Age must be > 18");
		}
	}
}

public class CustomExceptionOfAgeValidation {
	
	public static void main(String[] args) {
		try {
			CustomException.validate(1);
			System.out.println("Age is validation is done");
		}
		catch(Exception e) {
			 // getMessage() is coming from Throwable class 
			System.out.println(e.getMessage()); // where the actual message is store during constructor chaining
		}										
	}
}





