package miscellaneous;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import pojoClass.utility.ProjectPojo;

import static io.restassured.RestAssured.*;
import static io.restassured.config.LogConfig.logConfig;

import org.testng.annotations.Test;

public class DataMasking {

	@Test
    public void masking() {
        ProjectPojo p = new ProjectPojo("H2O2_48", "Created", "Chandhu", 0);

        given()
            .config(RestAssured.config().logConfig(logConfig().blacklistHeader("Content-Type")))
            .body(p)
            .contentType(ContentType.JSON)
        .when()
            .post("http://49.249.28.218:8091/addProject")
        .then()
            .log().all();
    }
}
