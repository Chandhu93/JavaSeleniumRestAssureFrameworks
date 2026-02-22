package miscellaneous;

import static io.restassured.RestAssured.*;

import java.io.File;

import org.testng.annotations.Test;

public class UploadImg {
	@Test
	public void img() {
		given()
		.multiPart(new File("C:\\Users\\Dell\\Desktop\\DogImage.jpg"))
		.when()
		.post("http://postman-echo.com/post")
		.then()
		.log().all();
		
	}
}
