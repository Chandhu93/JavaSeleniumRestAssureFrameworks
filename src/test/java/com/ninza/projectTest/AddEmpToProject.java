package com.ninza.projectTest;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.baseClass.BaseClass;
import com.ninza.hrm.constants.endpoints.EndPointsInterface;
import com.ninza.pojoClassUtility.EmployePOJO;
import com.ninza.pojoClassUtility.ProjectPojo;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.sql.SQLException;

public class AddEmpToProject extends BaseClass {

	ProjectPojo pObj;
	@Test
	public void addEmpProject() throws IOException, SQLException {

		String projectName= "RAW"+jLib.getRandomNum();
		String user= "user_"+jLib.getRandomNum();

		// Api-1 Add a project in server
		ProjectPojo pObj = new ProjectPojo(projectName, "Created", "Chandhu", 0);

		Response resp1 = given()
				.spec(specReqObj)
				.body(pObj)
				.when()
				.post(EndPointsInterface.ADDPROJ);
		resp1.then()
		.assertThat().statusCode(201)
		.spec(specRespObj)
		.log().all();
		String actProjectName =resp1.jsonPath().get("projectName");
		System.out.println(actProjectName);	

		// Api-2 Add a emp to project
		EmployePOJO eObj = new EmployePOJO("TE", "09/09/1999", "chandhu@gmail.com", user, 
				6, "9876543210", projectName, "ROLE_EMPLOYEE", user);

		Response resp2	=given()
				.spec(specReqObj)
				.body(eObj)
				.when()
				.post(baseURI+EndPointsInterface.ADDEMP);
		resp2.then()
		.assertThat().statusCode(201)
		.assertThat().time(Matchers.lessThan(4000L))
		.spec(specRespObj)
		.log().all();

		boolean flag = dLib.executeQuery("select * from employee", 11, user);
		Assert.assertTrue(flag, "Employee in DB is verified");
	}

	@Test
	public void addEmpWithoutEmailTest() throws IOException {

		String projectName= "RAW"+jLib.getRandomNum();
		String user= "user_"+jLib.getRandomNum();

		// Api-1 Add a project in server
		ProjectPojo pObj = new ProjectPojo(projectName, "Created", "Chandhu", 0);

		Response resp1 = given()
				.spec(specReqObj)
				.body(pObj)
				.when()
				.post(EndPointsInterface.ADDPROJ);
		resp1.then()
		.assertThat().statusCode(201)
		.spec(specRespObj)
		.log().all();
		String actProjectName =resp1.jsonPath().get("projectName");
		System.out.println(actProjectName);	

		// Api-2 Add a emp to project
		EmployePOJO eObj = new EmployePOJO("TE", "09/09/1999", "", user, 
				6, "9876543210", projectName, "ROLE_EMPLOYEE", user);

		Response resp2	=given()
				.spec(specReqObj)
				.body(eObj)
				.when()
				.post(EndPointsInterface.ADDEMP);
		resp2.then()
		.assertThat().statusCode(500)
		.assertThat().time(Matchers.lessThan(4000L))
		.spec(specRespObj)
		.log().all();
	}

}








