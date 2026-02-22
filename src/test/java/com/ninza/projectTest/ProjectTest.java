package com.ninza.projectTest;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.baseClass.BaseClass;
import com.ninza.hrm.constants.endpoints.EndPointsInterface;
import com.ninza.pojoClassUtility.ProjectPojo;
import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.sql.SQLException;

import io.restassured.response.Response;

public class ProjectTest extends BaseClass {
	
	ProjectPojo pObj;
	
	@Test
	public void addProjectTest() throws IOException, SQLException {
		
		String expSucMsg= "Successfully Added";
		String projectName= "RAW_"+jLib.getRandomNum();
		
		// Add a project in server
		pObj = new ProjectPojo(projectName, "Created", "Chandhu", 0);
		Response resp = given()
				.spec(specReqObj)
				.body(pObj)
				.when()
				.post(EndPointsInterface.ADDPROJ);
		
		// verify projectName from the response
		resp.then()
		.assertThat().statusCode(201)
		.assertThat().time(Matchers.lessThan(3000L))
		.spec(specRespObj)
		.log().all();

		String projectId =resp.jsonPath().get("projectId");
		System.out.println(projectId);
		
		String actMsg =resp.jsonPath().get("msg");
		assertEquals(expSucMsg, actMsg);
		
		// verify the projectName in DB layer
		boolean flag = dLib.executeQuery("select * from project", 4, projectName);
		Assert.assertTrue(flag, "Project in DB is verified");
	}
	
	@Test(dependsOnMethods = "addProjectTest")
	public void createDuplicateProjectTest() throws IOException {
		
		ProjectPojo pObj1 = pObj;
		given()
		.spec(specReqObj)
		.body(pObj1)
		.when()
		.post(EndPointsInterface.ADDPROJ)
		.then()
		.assertThat().statusCode(409)
		.spec(specRespObj)
		.log().all();
	}

}







