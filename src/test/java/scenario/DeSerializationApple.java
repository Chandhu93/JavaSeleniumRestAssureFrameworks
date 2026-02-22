package scenario;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

public class DeSerializationApple {
	@Test
	public void deSerial() throws IOException {
		ObjectMapper oMp = new ObjectMapper();
		AppleMacPOJO ap = oMp.readValue(new File("./src/test/resources/appleMac.json"), AppleMacPOJO.class);
		System.out.print(ap.getData());
		System.out.print(ap.getName());
		System.out.print(ap.getDataObj());
	}
}
