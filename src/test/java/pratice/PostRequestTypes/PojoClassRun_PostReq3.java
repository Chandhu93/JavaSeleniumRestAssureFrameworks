package pratice.PostRequestTypes;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import pojoClass.utility.ProjectPojo;

import static io.restassured.RestAssured.*;

import java.util.Random;

public class PojoClassRun_PostReq3 {
	
	@Test
	public void jsonObject() {
		
		Random r = new Random();
		int randNum = r.nextInt(5000);
		
		ProjectPojo pObj = new ProjectPojo("HAL23"+randNum, "Created", "Chandhu", 0);
		
		given()
			.contentType(ContentType.JSON)
			.body(pObj)
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.assertThat().statusCode(201)
			.log().all();
		
	}

}
