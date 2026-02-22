package com.shoppersStack.shopperTests;

import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import com.shopperStack.shopperPOJOClassUtility.ShopperAddressPOJO;
import com.shopperStack.shopperPOJOClassUtility.ShopperOrdersPOJO;
import com.shoppersStack.baseClass.BaseAPIClass;
import com.shoppersStack.endpoints.EndpointsInterface;

import io.restassured.response.Response;

public class ShopperOrdersTest extends BaseAPIClass {
	// first add product to cart then place order b/c cart is empty
	int orderId;

	@Test
	public void getAllOrdersTest() {

		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer " + shopperToken)
				.when()
				.get(EndpointsInterface.ShopperOrder);
		resp.then()
		.statusCode(200)
		.log().all();
	}

	@Test (dependsOnMethods = "getAllOrdersTest")
	public void postOrderTest() {		// pass addressId as first parameter
		ShopperAddressPOJO sap = new ShopperAddressPOJO(117818, "78", "Bengaluru", "India", "SriNagara Ramalayam",
				"Chandhu", "9876543210", "560010",  "Karnataka","SriNagara", "Office");
		ShopperOrdersPOJO so = new ShopperOrdersPOJO(sap, "COD");

		Response resp= given()
				.spec(reqSpecificObj)
				.header("Authorization","Bearer " + shopperToken)
				.body(so)
				.when()
				.post(EndpointsInterface.ShopperOrder);
		resp.then()
		.statusCode(201)
		.log().all();
		
		orderId= resp.jsonPath().get("data.orderId");		
	}				

	@Test (dependsOnMethods = "postOrderTest")
	public void updateOrderTest() {		// pass addressId as first parameter

		Response resp= given()
				.spec(reqSpecificObj)
				.header("Authorization","Bearer " + shopperToken)
				.queryParam("status", "DELIVERED")
				.when()
				.patch(EndpointsInterface.ShopperOrder+"/"+orderId); 	
		resp.then()
		.statusCode(200)
		.log().all();
		
		orderId= resp.jsonPath().get("data.orderId");
	}

	@Test (dependsOnMethods = "updateOrderTest")
	public void getOrdersInvoice() {
		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer " + shopperToken)
				.when()
				.get(EndpointsInterface.ShopperOrder+"/"+orderId+"/invoice");
		resp.then()
		.statusCode(200)
		.log().all();

	}
}
