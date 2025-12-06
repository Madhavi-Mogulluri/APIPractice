package authetications;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Basicauth {
	@Test
	public void basicAuthTest() {
		
		given()
			.baseUri("https://the-internet.herokuapp.com")
			.auth()
			.basic("admin", "admin")
		.when()
			.get("/basic_auth")
		.then().log().all()
			.statusCode(200);
		
	}
	
	@Test
	public void digestiveAuthTest() {
		
		given()
			.baseUri("https://postman-echo.com")
			.auth()
			.digest("postman", "password")
		.when()
			.get("/digest-auth")
		.then().log().all()
			.statusCode(200);
		
	}
	
	@Test
	public void preemptiveAuthTest() {
		
		given()
			.baseUri("https://the-internet.herokuapp.com")
			.auth()
			.preemptive().basic("admin", "admin")
		.when()
			.get("/basic_auth")
		.then().log().all()
			.statusCode(200);
		
	}
// API key
	@Test
	public void ApIKeyAuthTest() {
		
		given()
			.baseUri("https://generativelanguage.googleapis.com")
			.header("X-goog-api-key","AIzaSyCj9HG41Lo0B1f2ga7xz6mbWdTkApXt4yg")
			.contentType(ContentType.JSON)
			.body("{\n"
					+ "    \"contents\": [\n"
					+ "        {\n"
					+ "            \"parts\": [\n"
					+ "                {\n"
					+ "                    \"text\": \"Explain what is xpath?\"\n"
					+ "                }\n"
					+ "            ]\n"
					+ "        }\n"
					+ "    ]\n"
					+ "}")
		.when().urlEncodingEnabled(false)
			.post("/v1beta/models/gemini-2.0-flash:generateContent")
		.then().log().all()
			.statusCode(200);
		
	}
	
}
