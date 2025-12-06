package GetApiwithBDD;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
public class GetwithBDD {
	
	@Test
	public void getAllUsers() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		given().log().all()
		.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
		.when().log().all()
		.get("/public/v2/users")
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.and()
		.statusLine("HTTP/1.1 200 OK");
		
		
	}
	@Test
	public void authTest() {
		
		RestAssured.baseURI = "https://gorest.co.in/";
		given()
		.header("Authorization","Bearer --hr")
		.when()
		.get("/public/v2/users")
		.then()  
		.assertThat()
		.statusCode(401)
		.and()
		.statusLine("HTTP/1.1 401 Unauthorized");
		
		
	}
	
	

}
