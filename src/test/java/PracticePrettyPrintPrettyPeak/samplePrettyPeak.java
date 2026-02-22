package PracticePrettyPrintPrettyPeak;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class samplePrettyPeak {
	@Test
	public void sample() {
		JSONObject j = new JSONObject();
		j.put("createdBy", "Chandhu");
        j.put("projectName", "Mirae");
        j.put("status", "Created");
        j.put("teamSize", 0);
		
		Response resp = given()
					.contentType(ContentType.JSON)
					.body(j)
					.when()
					.post("http://49.249.28.218:8091/addProject");
				resp.prettyPrint();
				System.out.println("==============");
				resp.prettyPeek();
				
	}

}
