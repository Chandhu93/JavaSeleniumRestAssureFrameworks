package com.backend.testingWithoutBDD;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class SampleTestForReadTest {
	
	@Test
	public void getDataFromServer() {
	
		Response rep =RestAssured.get("http://49.249.28.218:8091/projects");
		rep.then().assertThat().statusCode(200);
		rep.then().log().all();
		
	}
	
	
	

}
