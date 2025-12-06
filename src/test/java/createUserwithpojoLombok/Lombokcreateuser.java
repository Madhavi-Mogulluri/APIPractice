package createUserwithpojoLombok;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;
import createuserwithPOJO.User;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Lombokcreateuser {
	public String getRandomEmailId() {
		return "apiautomation" + System.currentTimeMillis() + "@open.com";
	}
	
	
	@Test
	public void createUserTest() {
		String emailID = getRandomEmailId();
		
		CreateUserwithLombok u1 = new CreateUserwithLombok("madhu",emailID,"male","active");
		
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
		Assert.assertEquals(res.statusCode(), 200);
		
	JsonPath js =	res.jsonPath();
		int id = js.getInt("id");
		System.out.println(id);
	}

}
