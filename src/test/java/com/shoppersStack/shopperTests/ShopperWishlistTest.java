package com.shoppersStack.shopperTests;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import com.shopperStack.shopperPOJOClassUtility.ProductAndQuantityPOJO;
import com.shoppersStack.baseClass.BaseAPIClass;
import com.shoppersStack.endpoints.EndpointsInterface;

import io.restassured.response.Response;

public class ShopperWishlistTest extends BaseAPIClass {
	ProductAndQuantityPOJO prodQun;
	int productId;

	@Test
	public void postToWishlistTest() {

		prodQun = new ProductAndQuantityPOJO("100", "1");
		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer " + shopperToken)
				.body(prodQun)
				.when()
				.post(EndpointsInterface.ShopperWishlist);
		resp.then()
		.statusCode(201)
		.body("data.productId", Matchers.equalTo(100)) // if pass [0] is array, matchers fails b/c 100 is int
		.body("data.quantity", Matchers.equalTo(1))
		.log().all();
		
		productId = resp.jsonPath().getInt("data[0].productId"); //[0] b/c product is in array
	}

	@Test (dependsOnMethods = "postToWishlistTest")
	public void getWhishListTest() {
		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer " + shopperToken)
				.when()
				.get(EndpointsInterface.ShopperWishlist);
		resp.then()
		.statusCode(200)
		.body("data[0].productId", Matchers.equalTo(100))
		.log().all();
	}

	@Test (dependsOnMethods = "getWhishListTest") 
	public void deleteWishlistTest() {
		Response resp = given()
				.spec(reqSpecificObj)
				.header("Authorization", "Bearer " + shopperToken)
				.when()
				.delete(EndpointsInterface.ShopperWishlist+"/"+productId);
		resp.then()
		.statusCode(204)
		.log().all();

	}

}
