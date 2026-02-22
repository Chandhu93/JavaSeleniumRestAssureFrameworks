package supplyChainManagement;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
public class RetailerTest {
	Response resp;
	String retailerName = "";
	String BaseURI="";
	String retailerId="";
	String token="";
	RetailerPOJO rp;
	
	@Test(priority = 0)
	public void createRetailer() {
		rp= new RetailerPOJO("Mirea", "9876543210","mirea@gmail.com", "Bengulure, Karanataka", "560056");
		resp = given()
				.contentType(ContentType.JSON)
				.body(rp)
				.auth().oauth2(token)
				.when()
				.post(BaseURI+"/addRetailer");
		
		resp.then().statusCode(201);
		resp.then().time(Matchers.lessThan(1000L));
		resp.then().body("RetailerName", Matchers.contains("Mirea"));
		resp.then().body("Phone", Matchers.equalTo("9876543210"));
		resp.then().body("MailId", Matchers.equalTo("mirea@gmail.com"));
		resp.then().body("Zipcode", Matchers.equalTo("560056"));
		
		retailerId= resp.jsonPath().getString("RetailerId");
	}
	
	@Test(priority = 1)
	public void getRetailer() {
		resp = given()
				.auth().oauth2(token)
				.when()
				.get(BaseURI+"/getRetailer/"+retailerId);
		
		resp.then().statusCode(200);
		resp.then().time(Matchers.lessThan(600L));
	}
	
	@Test(priority = 2)
	public void putRetalier() {
		rp= new RetailerPOJO("mirea", "9876543210","mirea@gmail.com", "Mysore, Karanataka", "560078");
		resp= given()
				.contentType(ContentType.JSON)
				.body(rp)
				.auth().oauth2(token)
				.when()
				.put(BaseURI+"/putRetailer/"+retailerId);
		
		resp.then().statusCode(200);
		resp.then().time(Matchers.lessThan(800L));
		
		// here "address" is path from response body. body(<JSON_PATH>, <MATCHER>)
		resp.then().body("Address", Matchers.equalTo("Mysore, Karanataka")); 
	}
	@Test(priority = 3)
	public void patchRetailer() {
		 
		rp.setZipcode("560070");
		resp= given()
				.contentType(ContentType.JSON)
				.body(rp)
				.auth().oauth2(token)
				.when()
				.patch(BaseURI+"/patchRetailer/"+retailerId);
		
		resp.then().statusCode(200);
		resp.then().time(Matchers.lessThan(800L));
		// here "Zipcode" is path from response body. body(<JSON_PATH>, <MATCHER>)
		resp.then().body("Zipcode", Matchers.equalTo("560070"));
	}
	@Test(priority = 4)
	public void deleteRetailer() {
		resp= given()
				.when().delete(BaseURI+"/deleteRetailer/"+retailerId);
		resp.then().statusCode(204);
		resp.then().time(Matchers.lessThan(500L));
	}
	
}












