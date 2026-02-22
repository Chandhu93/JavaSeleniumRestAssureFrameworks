package parameterTypes;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class PathParam {
	
	@Test
	public void path() {
		
		given()
			.pathParam("projectId", "TY_PROJ_2025")
		.when()
			.get("http://49.249.28.218:8091/project/{projectId}")
		.then()
		.log().all();
		
	}

}
