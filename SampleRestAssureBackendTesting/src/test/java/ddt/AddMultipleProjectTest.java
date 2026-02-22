package ddt;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.IOException;

public class AddMultipleProjectTest {
	
	@Test(dataProvider = "getData")	
	public void test(String pName, String status) {
		
		String reqBody="{\r\n"
				+ "  \"createdBy\": \"string\",\r\n"
				+ "  \"projectName\": \""+pName+"\",\r\n"
				+ "  \"status\": \""+status+"\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
			
		given()
		.contentType(ContentType.JSON)
		.body(reqBody)
		.when()
		.post("http://49.249.29.5:8091/addProject")
		.then()
		.log().all();
	}
	
	@DataProvider
	public Object[][] getData() throws  IOException {
		ExcelUtility eLib = new ExcelUtility();
		int count = eLib.getRowcount("projectSheet");
		Object[][] objArr = new Object[count][2];
		
		for (int i=0; i<count ; i++ ) {
			objArr[i][0] = eLib.getDataFromExcel("projectSheet", i+1, 0);
			objArr[i][1] = eLib.getDataFromExcel("projectSheet", i+1, 1);
		}
		return objArr;
	}
}


