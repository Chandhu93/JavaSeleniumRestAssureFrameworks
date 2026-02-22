package com.smaple.curd.withBDDtest;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PutSmapleTest {
	
	@Test
	
	public void put() {
		
		JSONObject jObj = new JSONObject();
		
		jObj.put("createdBy", "Chandhu");
		jObj.put("projectName", "IAF44");  	// NH_PROJ_32408
		jObj.put("teamSize", 0);
		
		given()
			.contentType(ContentType.JSON)
			.body(jObj.toJSONString())
		.when()
			.put("http://49.249.28.218:8091/project/NH_PROJ_32408")
			.then()
			.log().all();
		
	}

}








