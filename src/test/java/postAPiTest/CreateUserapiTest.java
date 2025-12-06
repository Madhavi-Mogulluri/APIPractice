package postAPiTest;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
public class CreateUserapiTest {
	
	//to generate random mail id 
	
	public String getRandomEmailId() {
		return "api automation" + System.currentTimeMillis() + "@open.com";
	}
	
	 
	
	@Test
	public void jsonStringTest() {
		
		baseURI = "https://gorest.co.in";
		String emailID = getRandomEmailId();
		
		given().log().all()
			.contentType(ContentType.JSON)
			.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODk5ZGIwM2FlMzk1MjAwMTUwMzFlNGMiLCJpYXQiOjE3NTg2NTQ5NTB9.xN78_qyarv-kt568GnfHwxJU1LUuDR1ZTJ7ttA4-8Sg")
					
			.body("{\n"
					+ "    \"name\": \"hitesh\",\n"
					+ "    \"gender\": \"male\",\n"
					+ "    \"email\": \""+emailID+"\",\n"
					+ "    \"status\": \"active\"\n"
					+ "}")
		.when().log().all()
			.post("/public/v2/users")
		.then().log().all()
			.assertThat()
			.statusCode(201);
	
		
	}
	@Test
public void createUserwithJsonFile() throws Exception {
		
		baseURI = "https://gorest.co.in";
		String emailID = getRandomEmailId();
		
		String rawJson = new String(Files.readAllBytes(Paths.get("./resources/user.json")));
		String updatedJson = rawJson.replace("{{email}}", emailID);
		given().log().all()
			.contentType(ContentType.JSON)
			.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODk5ZGIwM2FlMzk1MjAwMTUwMzFlNGMiLCJpYXQiOjE3NTg2NTQ5NTB9.xN78_qyarv-kt568GnfHwxJU1LUuDR1ZTJ7ttA4-8Sg")
			.body(updatedJson)
		.when().log().all()
			.post("/public/v2/users")
		.then().log().all()
			.assertThat()
			.statusCode(201);
	
		
	}
	@Test
public void createUserwithJson() throws Exception {
		
		baseURI = "https://gorest.co.in";
		String emailID = getRandomEmailId();
		
		String rawJson = new String(Files.readAllBytes(Paths.get("./resources/user.json")));
		String updatedJson = rawJson.replace("{{email}}", emailID);
		Integer id = given().log().all()
			.contentType(ContentType.JSON)
			.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODk5ZGIwM2FlMzk1MjAwMTUwMzFlNGMiLCJpYXQiOjE3NTg2NTQ5NTB9.xN78_qyarv-kt568GnfHwxJU1LUuDR1ZTJ7ttA4-8Sg")
			.body(updatedJson)
		.when().log().all()
			.post("/public/v2/users")
		.then().log().all()
			.extract()
			.path("id");
		System.out.println(id);
	}

	
	
	

}
