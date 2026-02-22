package com.smaple.curd.withBDDtest;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class DeleteSampleTest {
	
	@Test
	
	public void delete() {
		
		given()
			.delete("http://49.249.28.218:8091/project/NH_PROJ_32265")
		.then()
			.log().all();
	}

}
