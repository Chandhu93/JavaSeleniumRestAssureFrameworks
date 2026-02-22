package miscellaneous;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class CookieTest {
	@Test
    public void cookie() {
	
     given()
     .cookie("username", "Chandhu").log().all()
     .when().get("http://49.249.28.218:8091/project/TY_PROJ_2001")
     .then().log().all();
     
}
}

