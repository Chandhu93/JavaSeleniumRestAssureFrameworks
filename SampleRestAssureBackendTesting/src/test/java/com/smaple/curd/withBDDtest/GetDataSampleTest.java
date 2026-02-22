package com.smaple.curd.withBDDtest;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;


public class GetDataSampleTest {
	@Test
	public void getData () {
		
		given()
			.get("http://49.249.28.218:8091/projects")
		.then()
			.log().all();
	}

}
