package com.smaple.curd.withBDDtest;

import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class PatchSmapleTest {

	@Test
	public void patch() {

		JSONObject jObj = new JSONObject();

		jObj.put("projectName", "IAF04");  	// NH_PROJ_32408

		given()
			.contentType(ContentType.JSON)
			.body(jObj.toJSONString())
		.when()
			.patch("http://49.249.28.218:8091/project/NH_PROJ_32408")
		.then()
			.log().all();

	}

}
