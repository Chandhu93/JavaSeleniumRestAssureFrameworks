package TrelloAPi;


import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class TrelloApiExample {
	@Test
	public void test() {
		String apiKey = "YOUR_API_KEY";
		String apiToken = "YOUR_TOKEN";

		RestAssured.baseURI = "https://api.trello.com";

		Response response = RestAssured
				.given()
				.queryParam("key", apiKey)
				.queryParam("token", apiToken)
				.when()
				.get("/1/members/me")
				.then()
				.statusCode(200)
				.extract()
				.response();

		System.out.println("Status code: " + response.getStatusCode());
		System.out.println("Body: " + response.asString());
	}


}
