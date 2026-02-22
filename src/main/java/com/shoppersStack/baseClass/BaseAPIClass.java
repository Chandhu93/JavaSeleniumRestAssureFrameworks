package com.shoppersStack.baseClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.shopperStack.genericUtility.FileUility;
import com.shopperStack.login.auth.ShopperLogin;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;

import java.io.IOException;

public class BaseAPIClass {
	
	FileUility fLib = new FileUility();
	
	public static RequestSpecification reqSpecificObj;
	public static ResponseSpecification respSpecificObj;
	public static String shopperToken;
	public static int shopperId;
	

	@BeforeSuite
	public void beforeSuite() throws IOException {
		
		String uri = fLib.getDataFromProperties("uri");
		
		RequestSpecBuilder requestSB = new RequestSpecBuilder();
		requestSB.setContentType(ContentType.JSON);
		requestSB.setBaseUri(uri);
		requestSB.setRelaxedHTTPSValidation();
		reqSpecificObj = requestSB.build();
		
		ResponseSpecBuilder responseSB = new ResponseSpecBuilder();
		responseSB.expectContentType(ContentType.JSON);
		respSpecificObj = responseSB.build();
		
		ShopperLogin getToken= new ShopperLogin();
		shopperToken = getToken.generateToken();
		
	}
	
	@AfterSuite
	public void afterSuite() {
		
	}
	
}
