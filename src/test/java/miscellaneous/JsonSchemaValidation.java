package miscellaneous;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import pojoClass.utility.ProjectPojo;

import static io.restassured.RestAssured.*;

import java.io.File;

public class JsonSchemaValidation {
	
	@Test
	public void jsonSchema() {

		ProjectPojo pObj= new ProjectPojo("H2O_393", "Created", "Chandhu", 0);
			
		Response resp =  given()
			.contentType(ContentType.JSON)
			.body(pObj)
			.when()
			.post("http://49.249.28.218:8091/addProject");
		
			resp.then()
			.body(JsonSchemaValidator.matchesJsonSchema(new File("./src/test/resources/jsonschema.json")))
			.log().all();
		
	}

}










