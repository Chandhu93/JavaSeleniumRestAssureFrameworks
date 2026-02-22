package mockTask;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class B {

	String token;

	@Test(priority = 1)
	public void to() {

		Response resp = given()
				.formParam("email", "test@airportgap.com")
				.formParam("password", "airportgappassword")
				.when()
				.post("https://airportgap.com/api/tokens");
		resp.then()
		.log().all();

		token = resp.jsonPath().get("token");
		System.out.println(token);	
	}


	@Test
	public void t()  {

		String token = "your_airport_gap_token"; // Replace with actual token

		given()
		.baseUri("https://airportgap.com")
		.header("Authorization", "Token " + token)
		.when()
		.get("/api/favorites")
		.then()
		.log().all();
		// Print response body
		//		        System.out.println("Response:\n" + response.asPrettyString());

	}

	@Test
	public void e() {
		String token = "your_airport_gap_token"; // Replace with your actual token

		Response response = given()
				.baseUri("https://airportgap.com")
				.header("Authorization", "Bearer token=" + token)
				.contentType("application/x-www-form-urlencoded")
				.formParam("airport_id", "JFK")
				.formParam("note", "My usual when visiting family")
				.when()
				.post("/api/favorites")
				.then()
				.statusCode(201)
				.extract().response();

		System.out.println("Response:\n" + response.asPrettyString());
	}


}

















