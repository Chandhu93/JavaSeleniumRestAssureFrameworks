package com.shoppersStack.shopperTests;

import static io.restassured.RestAssured.*;

import java.io.File;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.shopperStack.shopperPOJOClassUtility.ShopperAddressPOJO;
import com.shoppersStack.baseClass.BaseAPIClass;
import com.shoppersStack.endpoints.EndpointsInterface;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class ShopperAddressTest extends BaseAPIClass {
	ShopperAddressPOJO sap;
	int addressId;

	@Test
	public void getShopperAllAddressTest() {

		Response resp =given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer "+ shopperToken)
				.when()
				.get(EndpointsInterface.ShopperAddress);
		resp.then()
		.statusCode(200)
		.log().all();
	}

	@Test (dependsOnMethods = "getShopperAllAddressTest")
	public void postShopperAddressTest() {
		sap = new ShopperAddressPOJO(0, "45/i", "Bangalore", "India", "Siva Devastnam", "Chandhu", 
				"9765432100", "560078", "Karanataka", "JP Nagar", "Home");

		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer "+ shopperToken)
				.body(sap)
				.when()
				.post(EndpointsInterface.ShopperAddress);
		resp.then()
		.statusCode(201)
		.statusLine("HTTP/1.1 201")
		.body("data.city", Matchers.equalTo("Bangalore"))
		.body("data.country", Matchers.equalTo("India"))
		.body("data.phone", Matchers.equalTo("9765432100"))
		.body("data.pincode", Matchers.equalTo("560078"))
		.body("data.state", Matchers.equalTo("Karanataka"))
		.log().all();
		
		resp.then().body(JsonSchemaValidator.matchesJsonSchema(new File("")));
		addressId = resp.jsonPath().getInt("data.addressId");
	}

	@Test (dependsOnMethods = "postShopperAddressTest")
	public void getShopperAddressTest() {

		Response resp =given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer "+ shopperToken)
				.when()
				.get(EndpointsInterface.ShopperAddress+"/"+addressId);
		resp.then()
		.statusCode(200)
		.log().all();
	}

	@Test (dependsOnMethods = "getShopperAddressTest")
	public void updateTheAddressTest() {
		sap = new ShopperAddressPOJO(0, "45/i", "Bangalore", "India", "Siva Devastnam", "Chandhu", 
				"9876543201", "560078", "Karanataka", "JP Nagar", "Home");

		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer "+ shopperToken)
				.body(sap)
				.when()
				.put(EndpointsInterface.ShopperAddress+"/"+addressId);
		resp.then()
		.statusCode(200)
		.body("data.phone", Matchers.equalTo("9876543201"))
		.log().all();
		
		addressId = resp.jsonPath().getInt("data.addressId");	
	}

	@Test (dependsOnMethods = "updateTheAddressTest")
	public void deleteShopperAddressTest() {	
		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization","Bearer "+ shopperToken)
				.when()
				.delete(EndpointsInterface.ShopperAddress+"/"+addressId);
		resp.then()
		.statusCode(204)
		.log().all();

	}
}
