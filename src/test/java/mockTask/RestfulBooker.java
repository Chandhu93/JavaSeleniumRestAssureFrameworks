package mockTask;
import static io.restassured.RestAssured.*;
import org.testng.annotations.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class RestfulBooker  {
	String token;
	Object bookingId;

	@Test(priority = 1)
	public void generateToken()
	{
		String generateToken="{\r\n"
				+ "    \"username\" : \"admin\",\r\n"
				+ "    \"password\" : \"password123\"\r\n"
				+ "}";
		
		Response resp = given()
				.contentType(ContentType.JSON)
				.body(generateToken)
				
		.when()
			.post("https://restful-booker.herokuapp.com/auth");
		resp.then()
			.log().all();
		
		token = resp.jsonPath().get("token");
		System.out.println(token);
		
	}
	
	@Test(priority = 2)
	public void postCreateBooking()
	{
		String booking="{\r\n"
				+ "    \"firstname\" : \"Channhu\",\r\n"
				+ "    \"lastname\" : \"JP\",\r\n"
				+ "    \"totalprice\" : 1000,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2025-06-15\",\r\n"
				+ "        \"checkout\" : \"2025-06-20\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}";
		
		Response resp = given()
				.header("Content-Type","application/json")
				.auth().oauth2(token)
				.body(booking)
		.when()
			.post("https://restful-booker.herokuapp.com/booking");
		resp.then()
			.log().all();
		
		bookingId = resp.jsonPath().get("bookingid");
		System.out.println(bookingId);
	}
	
	@Test(priority = 3)
	public void partialUpdateBooking()
	{
		String update="{\r\n"
				+ "    \"firstname\" : \"YoYo\",\r\n"
				+ "    \"lastname\" : \"Brown\"\r\n"
				+ "}";
		
		Response resp = given()
				.header("Content-Type","application/json")
			.header("Accept","application/json")
			.header("Cookie","token="+token)
			.body(update)
		.when()
			.patch("https://restful-booker.herokuapp.com/booking/"+bookingId);
	resp.then()
			.log().all();
		
	}


}




