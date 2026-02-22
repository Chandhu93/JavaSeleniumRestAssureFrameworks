package requestChaining;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoClass.utility.ProjectPojo;


import java.util.Random;

public class Scenario_1_Delete_Project {
	
	@Test
	public void jsonObject() {
		
		Random r = new Random();
		int randNum = r.nextInt(5000);
		
		// Api-1 Add a project in server
		ProjectPojo pObj = new ProjectPojo("HAL_"+randNum, "Created", "Chandhu", 0);
		
		Response resp = given()
						.contentType(ContentType.JSON)
						.body(pObj)
					.when()
						.post("http://49.249.28.218:8091/addProject");
					resp.then()
						.assertThat().statusCode(201)
						.log().all();
					
				String projectId =resp.jsonPath().get("projectId");
				System.out.println(projectId);
		
		// Api-2 Add a delete in server
				given()
					.delete("http://49.249.28.218:8091/"+projectId)
				.then()
					.log().all();
	}

}







