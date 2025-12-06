package schemaValidation;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
public class FakeAPISchemaValidation {
	
	
	
	@Test
	public void getAllProductsSchemaTest() {
		
	given().log().all()
		.baseUri("https://fakestoreapi.com/")
		.when()
			.get("/products")
			.then().log().all()
				.assertThat()
				.statusCode(200)
				.and()
					.body(matchesJsonSchemaInClasspath("FakeProductsJsonSchema.json"));
	}

}
