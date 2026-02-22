package encryption;

import javax.crypto.SecretKey;

import org.testng.annotations.Test;

public class AESEncrpytTest {
	@Test
	public void test() throws Exception {
		
		String secretKey = "AcO3tEam@j!tu_#1";
		String data= "Chandhu";
		
		EncrytAndDecryptUtility ed = new EncrytAndDecryptUtility();
		ed.encrypt(data, secretKey);
		
	}

}
