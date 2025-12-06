package deSerialization;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.response.Response;

public class FakeStroreApiDeserialization {
	@Test
	public void getAllUsers() {
		
		
		baseURI = "https://fakestoreapi.com";
		Response response = given().log().all()
				.when()
			.get("/products");
		
		response.prettyPrint();
			
		ObjectMapper map = new ObjectMapper();
		try {
			FakestroreLombok products[] = map.readValue(response.getBody().asString(),FakestroreLombok[].class);
			
			for(FakestroreLombok product :products) {
				System.out.println(product.getId());
				System.out.println(product.getImage());
				System.out.println(product.getDescription());
				System.out.println(product.getTitle());
				System.out.println(product.getPrice());
				System.out.println(product.getCategory());
				System.out.println(product.getRating().getRate());
				System.out.println(product.getRating().getCount());
				System.out.println("---------");
			}
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}

	}
}
