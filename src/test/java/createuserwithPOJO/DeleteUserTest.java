package createuserwithPOJO;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

	public class DeleteUserTest {
		public String getRandomEmail() {

            return "apiautomation" + System.currentTimeMillis() + "open@mail.com";
		}

		@Test
		public void deleteTest() {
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
			
			
			System.out.println("-----3.Delete------");
			given().log().all()
			.header("Authorization", "Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
				.contentType(ContentType.JSON)
			.when()
				.delete("/public/v2/users/" + userId)
			.then().log().all()
				.assertThat()
				.statusCode(204);
			System.out.println("---4.get the user-----");
			
			String errorMesg =	given().log().all()
				.header("Authorization", "Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
			.when()
				.get("/public/v2/users/" + userId)
			.then().log().all()
				.assertThat()
				.statusCode(404)
				.and()
				.statusLine("HTTP/1.1 404 Not Found")
				.and()
				.extract()
				.path("message");
			
			System.out.println(errorMesg);
			
			
		}
	}


