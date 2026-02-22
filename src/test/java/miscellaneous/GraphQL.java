package miscellaneous;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static  io.restassured.RestAssured.*;

public class GraphQL {

	@Test
	public void getAll() {

		String quer="{ getAllProject{ projectId projectName status } }";
		given()
		.contentType(ContentType.JSON)
		.body(quer)
		.when()
		.post("http://49.249.28.218:8091/getAll")
		.then()
		.log().all();
	}

	@Test
	public void addProjectGraphql() { 	// NH_PROJ_52944

		String quer="mutation { addProject( projectName: \"H2O_444\", teamSize: 5, createdBy: \"Chandhu\", createdOn: \"2024-07-05\", status: \"Created\" ) { projectId projectName teamSize createdBy createdOn status } }";
		given()
		.contentType(ContentType.JSON)
		.body(quer)
		.when()
		.post("http://49.249.28.218:8091/addProject-graphql")
		.then()
		.log().all();
	}

	@Test
	public void getProjectByProjectId() {

		String quer="{ findProject(projectId:\"NH_PROJ_52944\"){ projectId projectName status createdBy teamSize } }";
		given()
		.contentType(ContentType.JSON)
		.body(quer)
		.when()
		.post("http://49.249.28.218:8091/getProjectByProjectId")
		.then()
		.log().all();
	}

	@Test
	public void updateProjectGraphql() {

		String quer="mutation { updateProject( projectId: \"NH_PROJ_52944\" projectName: \"O2_99\", teamSize: 0, createdBy: \"Chandhu\", createdOn: \"2024-07-05\", status: \"Created\" ) { projectId projectName teamSize createdBy createdOn status } }";
		given()
		.contentType(ContentType.JSON)
		.body(quer)
		.when()
		.post("http://49.249.28.218:8091/updateProject-graphql")
		.then()
		.log().all();
	}

}







