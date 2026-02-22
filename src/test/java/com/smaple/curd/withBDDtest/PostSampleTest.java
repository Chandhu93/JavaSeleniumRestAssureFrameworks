package com.smaple.curd.withBDDtest;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PostSampleTest {
	@Test
	public void postToServer() {
		
		JSONObject jObj = new JSONObject();
		jObj.put("createdBy", "Chandhu");	// NH_PROJ_32408
		jObj.put("projectName", "IAF");  
		jObj.put("status", "Created");
		jObj.put("teamSize", 0);

		given()
			.contentType(ContentType.JSON)
			.body(jObj.toJSONString())
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.assertThat().statusCode(201)
			.log().all();
	}


}
