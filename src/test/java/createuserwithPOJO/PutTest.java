package createuserwithPOJO;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class PutTest {
	public String getRandomEmail() {
		return "apiautomation" + System.currentTimeMillis() + "open@mail.com";
	}
	@Test
	public void putTest() {
		baseURI = "https://gorest.co.in";
		System.out.println("------1.post------");
		String emailID = getRandomEmail();
		User u1 = new User("Rudra", emailID, "male", "active");
		int userId = given().log().all()
				.header("Authorization", "Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
				.contentType(ContentType.JSON).body(u1).when().post("/public/v2/users").then().log().all().assertThat()
				.statusCode(201).extract().path("id");
		
		System.out.println("------2.get------");
		
		Response res = given()
				.header("Authorization", "Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
				.when().get("/public/v2/users/" + userId);

		res.prettyPrint();
		Assert.assertEquals(res.statusCode(), 200);

		JsonPath js = res.jsonPath();
		int id = js.getInt("id");
		System.out.println(id);
		
		System.out.println("------3.put call------");
		u1.setName("Rudra Gannu");
		u1.setStatus("inactive");
		
		given().log().all()
		.header("Authorization", "Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
			.contentType(ContentType.JSON)
			.body(u1)
		.when()
			.put("/public/v2/users/" + userId)
		.then().log().all()
			.assertThat()
			.statusCode(200)
			.and()
				.body("id", equalTo(userId))
				.body("name",equalTo(u1.getName()))
				.body("status",equalTo(u1.getStatus()));
		
		System.out.println("--4.get call");
		

		
		Response response = given()
				.header("Authorization", "Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
				.when().get("/public/v2/users/" + userId);

		res.prettyPrint();
		Assert.assertEquals(response.statusCode(), 200);

		JsonPath js1 = res.jsonPath();
		int id1 = js1.getInt("id");
		System.out.println(id1);
		
		
	}
}