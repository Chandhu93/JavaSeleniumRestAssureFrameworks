package miscellaneous;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class WireMock {
	@Test
	public void test() {
		String data="{\r\n"
				+ "\"debitCardNum\" :1234567887654321,\r\n"
				+ "\"cvv\" :543,\r\n"
				+ "\"expDate\": 28/30\r\n"
				+ "}";
		
		given()
		.contentType(ContentType.JSON)
		.body(data)
		.when()
		.post("http://localhost:9999/debitCard")
		.then()
		.log().all();
		
		
		
	}

}
