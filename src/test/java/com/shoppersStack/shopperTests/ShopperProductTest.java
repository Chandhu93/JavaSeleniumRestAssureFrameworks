package com.shoppersStack.shopperTests;

import org.testng.annotations.Test;

import com.shoppersStack.baseClass.BaseAPIClass;
import com.shoppersStack.endpoints.EndpointsInterface;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class ShopperProductTest extends  BaseAPIClass{
	
	@Test
	public void getAllProductTest() {
		Response resp= given()
					.spec(reqSpecificObj)
					.header("Authorization", "Bearer " + shopperToken)
					.when()
					.get(EndpointsInterface.AllProduts);
		resp.then()
		.statusCode(200)
		.log().headers()
		.log().body();
		
	}
	
	@Test(dependsOnMethods = "getAllProductTest")
	public void getProductByZoneTest() {
		Response resp= given()
					.spec(reqSpecificObj)
					.queryParam("zoneId", "ALPHA")
					.when()
					.get(EndpointsInterface.ProdutsByZone);
					
		resp.then()
		.statusCode(200)
		.log().all();
	}
}
