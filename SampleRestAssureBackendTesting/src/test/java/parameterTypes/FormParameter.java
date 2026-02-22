package parameterTypes;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class FormParameter {
	
	@Test
	public void form() {
		
		given()
		.formParam("teamSize", 10)
		.log().all()
		.when()
		.post("http://49.249.28.218:8091/project")
		.then()
		.log().all();
					
		
		
		
		
		
	}

}









