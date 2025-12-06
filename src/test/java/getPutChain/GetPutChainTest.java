package getPutChain;
import static io.restassured.RestAssured.*;

import java.util.List;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetPutChainTest {
	
	@Test
	public void getusersandUpdate() throws Exception {
		
	Response response =	given().log().all()
			.baseUri("https://gorest.co.in")
			.header("Authorization", "Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
		.when()
			.get("/public/v2/users");
		
	
//for each loop should be there to update each list		
		ObjectMapper map = new ObjectMapper();
		
		User users[] = map.readValue(response.getBody().asString(),User[].class );
		
		for(User user :users) {
			
		user.setName(user.getName()+ " test");
		int userID = user.getId();
		
			given()
				.baseUri("https://gorest.co.in")
				.header("Authorization", "Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
				.contentType(ContentType.JSON)
				.body(user)
			.when()
				.put("/public/v2/users" + userID)
				.then()
				.extract()
					.response();
			
		System.out.println("updated userName is " + user.getName());	
			
		}
		
	}

}
