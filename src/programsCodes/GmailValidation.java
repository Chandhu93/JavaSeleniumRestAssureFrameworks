package programsCodes;

public class GmailValidation {

	public static void main(String[] args) {

	    String mail = "siva@gmail.com";
	    boolean flag = true;

	    String[] parts = mail.split("@");
	    if (parts.length != 2) {
	        System.out.println("Not a valid Email");
	        return;
	    }

	    String username = parts[0];
	    String domain = parts[1];

	    // Validate user name
	    for (int i = 0; i < username.length(); i++) {
	        char ch = username.charAt(i);
	        if (!(Character.isLowerCase(ch) || Character.isDigit(ch))) {
	            flag = false;
	            break;
	        }
	    }

	    // Validate domain
	    if (flag && domain.equals("gmail.com")) System.out.println(mail + "\nIs a valid Email");
	    else System.out.println("Not a valid Email");

	}
}
