package pratice.PostRequestTypes;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.File;

public class JsonFile_PostReq {

	@Test
	public void jsonObject() {

		File fObj = new File("./project.json");

		given()
			.contentType(ContentType.JSON)
			.body(fObj)
		.when()
			.post("http://49.249.28.218:8091/addProject")
		.then()
			.assertThat().statusCode(201)
		.log().all();

	}

}
