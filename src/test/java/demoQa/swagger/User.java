package demoQa.swagger;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Random;

public class User {
	
	String baseURL = "https://demoqa.com";
	HashMap<String, String> body;
	String userId=""; 
	String token="";
	
	@Test(priority = 1)
	public void createUser() {
		int rand = new Random().nextInt(1000);
		body = new HashMap<String, String>();
		body.put("userName", "Reynolds"+rand+"");
		body.put("password", "Reynolds@123");
		
		RestAssured.baseURI= baseURL;
		
		Response resp = given()
						.contentType(ContentType.JSON)
						.body(body)
						.when()
						.post("/Account/v1/User");
		
		resp.then().assertThat().log().all();
		resp.then()
				.statusCode(201)
				.body("username", Matchers.equalTo("Reynolds"+rand+""));
		
		userId = resp.jsonPath().getString("userID");
	}
	
	@Test(dependsOnMethods = "createUser")
	public void createToken() {
		RestAssured.baseURI= baseURL;
		
		Response resp = given()
				.contentType(ContentType.JSON)
				.body(body)
				.when()
				.post("/Account/v1/GenerateToken");
		
		resp.then().assertThat().log().all();
		resp.then()
				.statusCode(200)
				.body("status", Matchers.equalTo("Success"))
				.body("result", Matchers.equalTo("User authorized successfully."));
		
		token = resp.jsonPath().getString("token");
		System.out.println(token);
		System.out.println(userId);
	}
	
	@Test (dependsOnMethods = "createToken")
	public void getUser() {
		RestAssured.baseURI= baseURL;
		Response resp = given()
				.contentType(ContentType.JSON)
				.auth().oauth2(token)
				.pathParams("UUID",userId)
				.when()
				.get("/Account/v1/User/{UUID}");
		
		resp.then().assertThat().log().all();
		resp.then()
				.statusCode(200);
		
	}	
	
	@Test (dependsOnMethods = "getUser")
	public void deleteUser() {
		RestAssured.baseURI= baseURL;
		
		Response resp = given()
				.contentType(ContentType.JSON)
				.auth().oauth2(token)
				.when()
				.delete("/Account/v1/User/"+userId);
		
		resp.then().assertThat().log().all();
		resp.then()
				.statusCode(204);
	}	
	
}
