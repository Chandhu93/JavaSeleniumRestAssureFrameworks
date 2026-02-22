package com.backend.testingWithoutBDD;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SampleTestForCompleteUpdate {
		
	@Test
	public void puttDataToServer() {
		
		JSONObject jObj = new JSONObject();

		jObj.put("createdBy", "Chandhu");
		jObj.put("projectName", "Ideal_Forge99");
		jObj.put("status", "Created");
		jObj.put("teamSize", 0);

		RequestSpecification req = RestAssured.given();
		req.contentType(ContentType.JSON);
		req.body(jObj.toJSONString());
		
		Response resp = req.put("http://49.249.28.218:8091/project/NH_PROJ_32265");
		resp.then().log().all();
		//resp.then().assertThat().statusCode(201); 
		
	}
	

}












