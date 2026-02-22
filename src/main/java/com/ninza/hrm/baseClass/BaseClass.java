package com.ninza.hrm.baseClass;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.ninza.hrm.genericUtility.DatabaseUtility;
import com.ninza.hrm.genericUtility.FileUtility;
import com.ninza.hrm.genericUtility.JavaUtility;
import com.ninza.hrm.genericUtility.TokenManager;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseClass {

	public JavaUtility jLib = new JavaUtility();
	public FileUtility fLib = new FileUtility();
	public DatabaseUtility dLib = new DatabaseUtility();

	public static RequestSpecification specReqObj;
	public static ResponseSpecification specRespObj;

	public TokenManager tMag = new TokenManager();
	public static String token;

	@BeforeSuite
	public void beforeSuite() throws SQLException, IOException {

		String baseURI = fLib.getDataFromProperties("BASEURI");

		dLib.connectToDB();
		System.out.println("===== DB is connected =====");

		RequestSpecBuilder reqBuilder = new RequestSpecBuilder();
		reqBuilder.setContentType(ContentType.JSON);
		reqBuilder.setBaseUri(baseURI);
		specReqObj = reqBuilder.build();

		ResponseSpecBuilder respBuilder = new ResponseSpecBuilder();
		respBuilder.expectContentType(ContentType.JSON);
		specRespObj = respBuilder.build();
	}

	@BeforeClass
	public void beforeClass() {
		token = tMag.getAccessToken();
	}


	@AfterSuite
	public void afterSuite () throws SQLException {
		dLib.closeDbConnection();
		System.out.println("===== DB connection is closed =====");
	}


}
