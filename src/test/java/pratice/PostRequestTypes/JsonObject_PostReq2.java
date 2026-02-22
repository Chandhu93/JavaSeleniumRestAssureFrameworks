package pratice.PostRequestTypes;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class JsonObject_PostReq2 {
	
	@Test
	public void jsonObject() {
		
		JSONObject jObj = new JSONObject();
		jObj.put("createdBy", "Chandhu");
		jObj.put("status", "created");
		jObj.put("teamSize", 0);
		jObj.put("projectName", "IAF393");
		
		given()
			.contentType(ContentType.JSON)
			.body(jObj.toJSONString())
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.assertThat().statusCode(201)
			.log().all();
		
	}

}
