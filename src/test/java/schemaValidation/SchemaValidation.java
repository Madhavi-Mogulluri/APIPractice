package schemaValidation;
import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;

public class SchemaValidation {

	@Test
	public void schemaValidationTest() {
		
		
		given()
			.baseUri("https://gorest.co.in")
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
		.when()
			.get("/public/v2/users")
		.then().log().all()
			.statusCode(200)
			.body(matchesJsonSchemaInClasspath("userJsonScema.json"));
		
	}
	
	@Test
	public void singleUserSchemaValidationTest() {
		
		
		given()
			.baseUri("https://gorest.co.in")
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
		.when()
			.get("/public/v2/users/8209677")
		.then().log().all()
			.statusCode(200)
			.body(matchesJsonSchemaInClasspath("singleUserSchema.json"));
		
	}
	
	
}
