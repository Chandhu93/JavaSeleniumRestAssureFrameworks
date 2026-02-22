package parameterTypes;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class QueryParam {
	
	@Test
	public void query() {
		
		given()
		.queryParam("teamSize", 0)
		.when()
		.get("http://49.249.28.218:8091/project")
		.then()
		 .log().all();
		
		
	}

}
