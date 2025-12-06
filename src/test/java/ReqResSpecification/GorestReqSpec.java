package ReqResSpecification;

import org.testng.annotations.Test;

import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class GorestReqSpec {
	
	
	@Test
	public void getallUsers() {
		
	RequestSpecification request =	given().log().all()
			.baseUri("https://gorest.co.in")
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2");
			
		request.get("/public/v2/users")
			.then().log().all()
				.statusCode(200);
		
		
		request.get("/public/v2/users/8190387")
			.then().log().all()
			.statusCode(200);
		
	}

}
