package ReqResSpecification;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpecificationTest {
	
	

	@Test
	public void getallUsers() {
		
ResponseSpecification resspec =	(ResponseSpecification) RestAssured.expect()
			.statusCode(200)
			.header("Content-Type", "application/json; charset=utf-8");
			
		
		given().log().all()
			.baseUri("https://gorest.co.in")
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2") 
		.when()	
			.get("/public/v2/users")
		.then().log().all()
			.spec(resspec);
		
		
		
		
	}

}
