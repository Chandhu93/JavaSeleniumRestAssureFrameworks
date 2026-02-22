package com.shoppersStack.shopperTests;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import com.shopperStack.shopperPOJOClassUtility.ProductAndQuantityPOJO;
import com.shoppersStack.baseClass.BaseAPIClass;
import com.shoppersStack.endpoints.EndpointsInterface;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class ShopperCartTest extends BaseAPIClass{

	int itemId;
	int productId;
	
	@Test
	public void postProductToCartTest() {

		ProductAndQuantityPOJO prodQun = new ProductAndQuantityPOJO("100","1");
		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer " + shopperToken)
				.body(prodQun)
				.when()
				.post(EndpointsInterface.ShopperCarts);
		resp.then()
		.statusCode(201)
		.body("data.productId", Matchers.equalTo(100))
		.body("data.quantity", Matchers.equalTo(1))
		.log().all();
		
		itemId = resp.jsonPath().getInt("data.itemId");
		productId = resp.jsonPath().getInt("data.productId");

	}

	@Test (dependsOnMethods = "postProductToCartTest")
	public void putProductToCart()   {
		ProductAndQuantityPOJO prodQun = new ProductAndQuantityPOJO("100","2");
		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer " + shopperToken)
				.body(prodQun)
				.when()
				.put(EndpointsInterface.ShopperCarts+"/"+itemId);
		resp.then()
		.statusCode(200)
		.body("data.productId", Matchers.equalTo(100))
		.body("data.quantity", Matchers.equalTo(2))
		.log().all();
	}

	@Test (dependsOnMethods = "putProductToCart")
	public void getProductFromCart() {
		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer " + shopperToken)
				.when()
				.get(EndpointsInterface.ShopperCarts);
		resp.then()
		.statusCode(200)
		.log().all();
	}


	@Test (dependsOnMethods= "getProductFromCart")
	public void deleteProductFromCart() {

		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer " + shopperToken)
				.when()
				.delete(EndpointsInterface.ShopperCarts+"/"+productId);
		resp.then()
		.statusCode(200)
		.body("message", Matchers.equalTo("Success"))
		.log().all();
	}

}
