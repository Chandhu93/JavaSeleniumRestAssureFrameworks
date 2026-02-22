package com.shopperStack.login.auth;

import static io.restassured.RestAssured.given;

import com.shopperStack.shopperPOJOClassUtility.ShopperLoginPOJO;
import com.shoppersStack.baseClass.BaseAPIClass;
import com.shoppersStack.endpoints.EndpointsInterface;

import io.restassured.response.Response;

public class ShopperLogin   {	// This class cannot extend to BaseClass b/c we are creating an object of 
							// shopperLogin in BaseClase. It will be Cyclic dependency cause testNG Exception
	public String generateToken() {

		ShopperLoginPOJO slp = new ShopperLoginPOJO("chandhu.3445@gmail.com", "#9q#mmRHVayss", "SHOPPER");
		Response resp = given()
				.spec(BaseAPIClass.reqSpecificObj)
				.body(slp)
				.when()
				.post(EndpointsInterface.UsersLogin);
		resp.then()
		.spec(BaseAPIClass.respSpecificObj)
		.statusCode(200)
		.log().all();
		
		BaseAPIClass.shopperId = resp.jsonPath().get("data.userId");
		
		return	resp.jsonPath().get("data.jwtToken");
	}

}
