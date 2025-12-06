package ReqResSpecification;

import static io.restassured.RestAssured.*;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RequsetResponseTests {
	
	RequestSpecification reqSpec,reqSpecwithParam,reqSpecInvalid;
	ResponseSpecification resSpec,resSpec_401;
	
	@BeforeTest
	public void setUp() {
		reqSpec =	given().log().all()
				.baseUri("https://gorest.co.in")
				.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2");
		reqSpecInvalid =	given().log().all()
				.baseUri("https://gorest.co.in")
				.header("Authorization","invalid token")
				.body("{\n"
						+ "    \"name\": \"sukumar\",\n"
						+ "    \"gender\": \"male\",\n"
						+ "    \"email\": \"sukumar@gmail.com\",\n"
						+ "    \"status\": \"active\"\n"
						+ "}");
		reqSpecwithParam =	given().log().all()
				.baseUri("https://gorest.co.in")
				.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
				.queryParam("name", "Aayushmaan Pandey");
	resSpec = RestAssured.expect()
				.statusCode(200)
				.header("Content-Type", "application/json; charset=utf-8")
				.time(lessThan(2000L));
	resSpec_401 = RestAssured.expect()
			.statusCode(401);
			
	}
	@Test
	public void getUsersTest() {
		
		reqSpec.get("/public/v2/users")
			.then().log().all()
				.spec(resSpec);
		
	}
	@Test
	public void getUserswithqueryparamTest() {
		
		reqSpecwithParam
		.get("/public/v2/users")
			.then().log().all()
				.spec(resSpec);
		
	}
	
	@Test
	public void invalidAuthTest() {
		
		reqSpecInvalid.post("/public/v2/users")
		.then().log().all()
			.spec(resSpec_401);
	
		
	}
	

}
