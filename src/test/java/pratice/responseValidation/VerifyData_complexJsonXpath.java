package pratice.responseValidation;

import static io.restassured.RestAssured.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class VerifyData_complexJsonXpath {
	
	@Test
	public void sampleTest() {
		
		Response resp = given()
				.get("http://49.249.28.218:8091/projects-paginated");
		resp.then()
		.log().all();
		
		List<String> lst =JsonPath.read(resp.asString(), "content[*].projectName");
		for(String data: lst) {
			System.out.println(data); 
		}
		
		List<String> lst1 =JsonPath.read(resp.asString(), "content[*].[?(@.projectName=='Meesho')].projectId");
//		System.out.println(lst);													// pass projectName 
	
		String actProjectId = lst1.get(0);
		Assert.assertEquals(actProjectId, "TY_PROJ_2025");  //testNG assertion
		
		
	}

}





