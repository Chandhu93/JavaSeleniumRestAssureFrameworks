package scenario;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import java.io.File;

class AppleMacTest {
	@Test
	public void apple() {
		
		AppleMacPOJO ap = new AppleMacPOJO();
		Response resp = given() 
				.contentType(ContentType.JSON)
				.body(ap)
				.when()
				.post();
		resp.then()
		.assertThat().statusCode(201)
		.assertThat().contentType(ContentType.JSON)
		.assertThat().time(Matchers.lessThan(4000L))
		.body(JsonSchemaValidator.matchesJsonSchema(new File("src/test/resources/schema/apple-schema.json")))
		.log().all();
		
	}
}

