package postAPiTest;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import static org.hamcrest.Matchers.equalTo;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class CreateAUser {
	
	public String getRandomMailID() {
		return "apiautomation" + System.currentTimeMillis()+ "@opencart.com";
	}
	
	
	@Test
	public void createUser() throws Exception {
		
		baseURI = "https://gorest.co.in";
		String emailID = getRandomMailID();
		
	String rawJson =	new String(Files.readAllBytes(Paths.get("./resources/user.json")));
		String UpdatedJson = rawJson.replace("{{email}}", emailID);
		
		int userId = given().log().all()
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
			.contentType(ContentType.JSON)
			.body(UpdatedJson)
		.when()
			.post("/public/v2/users")
		.then().log().all()
			.extract()
			.path("id");
		
		System.out.println("created userId is " + userId);
		
		given().log().all()
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
		.when()
			.get("/public/v2/users/" + userId)
		.then().log().all()
			.assertThat()
			.statusCode(200)
			.body("id", equalTo(userId))
			.body("name", equalTo("madhu"));
		
		
		
		
		
		
		
	}
	
	
	

}
