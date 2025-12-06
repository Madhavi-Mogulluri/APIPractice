package deSerialization;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import createUserwithpojoLombok.CreateUserwithLombok;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class DeserializationwithGet {
	public String getRandomEmailId() {
		return "apiautomation" + System.currentTimeMillis() + "@open.com";
	}
	
	
	@Test
	public void createUserTest() {
		String emailID = getRandomEmailId();
		
		Lombokcreateuser u1 = new Lombokcreateuser(null,"madhu",emailID,"male","active");
		
		baseURI = "https://gorest.co.in";
		
	int userId = given().log().all()
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
		.contentType(ContentType.JSON)
		.body(u1)
	.when()
		.post("/public/v2/users")
	.then()	.log().all()
		.assertThat()
			.statusCode(201)
		.extract()
		.path("id");
		System.out.println("------2.GetCall------");
		Response res =given()
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
		.when()
			.get("/public/v2/users/" + userId);
		
		res.prettyPrint();
		
		ObjectMapper mapper = new ObjectMapper();
		try {
			Lombokcreateuser u2 = mapper.readValue(res.getBody().asString(), Lombokcreateuser.class);
			Assert.assertEquals(userId, u2.getId());
			Assert.assertEquals(u1.getName(), u2.getName());
			Assert.assertEquals(u1.getStatus(), u2.getStatus());
			Assert.assertEquals(u1.getEmail(), u2.getEmail());
			Assert.assertEquals(u1.getGender(), u2.getGender());
		} catch (JsonProcessingException e) {
			
			e.printStackTrace();
		}
		
		

	}
}
