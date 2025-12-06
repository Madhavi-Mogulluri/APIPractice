package deSerialization;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.response.Response;
public class JsonresponseasAnArray {
	
	@Test
	public void getAllUsers() {
		
		
		baseURI = "https://gorest.co.in";
		Response response = given().log().all()
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
		.when()
			.get("/public/v2/users");
		
		response.prettyPrint();
			
		ObjectMapper map = new ObjectMapper();
		try {
			Lombokcreateuser users[] = map.readValue(response.getBody().asString(),Lombokcreateuser[].class);
			
			for(Lombokcreateuser user :users) {
				System.out.println("user id is "+user.getId());
				System.out.println("user email is "+user.getEmail());
				System.out.println("user gender is "+user.getGender());
				System.out.println("user id is "+user.getStatus());
				System.out.println("user name is "+user.getName());
				System.out.println("---------");
			}
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
		
	}
	
	
	

}
