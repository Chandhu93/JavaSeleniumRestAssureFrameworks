package com.backend.testingWithoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForPostTest {
	@Test
	public void postDataToServer() {

		JSONObject jObj = new JSONObject();

		jObj.put("createdBy", "Chandhu");
		jObj.put("projectName", "Ideal_Forge");  // NH_PROJ_32265
		jObj.put("status", "Created");
		jObj.put("teamSize", 0);

		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jObj.toJSONString());

		Response resp = req.post("http://49.249.28.218:8091/addProject");
		resp.then().log().all();
		resp.then().assertThat().statusCode(201); 
		
	}

}
