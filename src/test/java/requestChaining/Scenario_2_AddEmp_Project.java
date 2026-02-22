package requestChaining;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojoClass.utility.EmployePOJO;
import pojoClass.utility.ProjectPojo;

import static io.restassured.RestAssured.*;

import java.util.Random;

public class Scenario_2_AddEmp_Project {
	
	@Test
	public void addEmpProject() {
		Random r = new Random();
		int randNum = r.nextInt(5000);
		
		// Api-1 Add a project in server
		ProjectPojo pObj = new ProjectPojo("HAL_"+randNum, "Created", "Chandhu", 0);

		Response resp = given()
						.contentType(ContentType.JSON)
						.body(pObj)
						.when()
						.post("http://49.249.28.218:8091/addProject");
					resp.then()
						.assertThat().statusCode(201)
						.log().all();
		String projectName =resp.jsonPath().get("projectName");
		System.out.println(projectName);	
		
				// Api-2 Add a emp to project
		EmployePOJO eObj = new EmployePOJO("TE", "09/09/1999", "chandhu@gmail.com", "user_"+randNum, 
										6, "9876543210", projectName, "ROLE_EMPLOYEE", projectName);
						
			given()
			.contentType(ContentType.JSON)
			.body(eObj)
			.when()
			.post("http://49.249.28.218:8091/employees")
			.then()
			.assertThat().statusCode(201)
			.log().all();
			
	}
}








