package encryption;

import java.util.Base64;

import org.testng.annotations.Test;

public class EncodeAndDecodeTest {
	
	@Test
	public void encodeAndDecode() {
		
		String encode = new String(Base64.getEncoder().encode("rmgyantra:rmgy@9999".getBytes()));
		System.out.println(encode);
		
		String decode = new String(Base64.getDecoder().decode(encode.getBytes()));
		System.out.println(decode);
	}

	@Test
	public void smapleTest() {
		
		String encode = new String(Base64.getEncoder().encode("ifliwfaseb".getBytes()));
		System.out.println(encode);
		
		String decode = new String(Base64.getDecoder().decode(encode.getBytes()));
		System.out.println(decode);
	}
	
	
}
