package pratice.responseValidation;

import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;

public class VerifyResponseBody_JsonPath {
	@Test
	public void tester() {
		
		Response resp = given()
					.get("http://49.249.28.218:8091/projects-paginated");
			resp.then()
			.log().all();
			
			resp.then().body("numberOfElements", Matchers.greaterThanOrEqualTo(20));
			resp.then().body("pageable.sort.unsorted", Matchers.equalTo(true));
			resp.then().body("content[0].projectId", Matchers.equalTo("TY_RPOJ_1981"));
			
			ArrayList<String> lst = resp.jsonPath().get("content.projectId");
			System.out.println(lst);
			
		
//			int data = resp.jsonPath().getInt("numberOfElements");
//			System.out.println(data);
//			
//			boolean data1 = resp.jsonPath().get("pageable.sort.unsorted");
//			System.out.println(data1);
//			
//			String data3 =resp.jsonPath().get("content[0].projectId");
//			System.out.println(data3);
			
	}

}





