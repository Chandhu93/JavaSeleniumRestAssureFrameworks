package parameterTypes;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class ParamParam {
	
	@Test
	public void param() {
		
			given()
			.param("teamSize", 0)
			.when()
			.post("http://49.249.28.218:8091/project")
			.then()
			.log().all();
	}

}
