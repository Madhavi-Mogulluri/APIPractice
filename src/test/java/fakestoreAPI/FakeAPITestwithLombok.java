package fakestoreAPI;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class FakeAPITestwithLombok {
	
	@Test
	public void createUserFakeAPI() {
		
		baseURI = "https://fakestoreapi.com";
		
	FakePoJo.Name name = new FakePoJo.Name("madhu","gannu");
	FakePoJo.Address.Geolocation geolocation  = new FakePoJo.Address.Geolocation("-37.3159","81.1496");	
	FakePoJo.Address address = new FakePoJo.Address("benguluru","perungudi",1,600096,geolocation);	
	FakePoJo userJson = new FakePoJo(7,"madhu","madhu@mail.com","admin@123",name,address,997654352,1);	
	
	given().log().all()
		.contentType(ContentType.JSON)
		.body(userJson)
	.when()
		.post("/users")
	.then().log().all()
		.statusCode(201);
	
	
	}
	
	@Test
	public void createUserFakeAPIwithLombok() {
		
		baseURI = "https://fakestoreapi.com";
		
	FakePoJo.Name name = FakePoJo.Name.builder()
							.firstName("madhu")
							.lastName("gannu")
							.build();
			
	FakePoJo.Address.Geolocation geolocation  = FakePoJo.Address.Geolocation.builder()
												.lat("-37.3159")
												.longitude("81.1496")
												.build();
	FakePoJo.Address address = FakePoJo.Address.builder()
			.city("benguluru")
			.street("perungudi")
			.number(1)
			.zipcode(600096)
			.geolocation(geolocation)
			.build();
	FakePoJo userJson = FakePoJo.builder()
			.id(7)
			.UserName("madhu")
			.email("madhu@mail.com")
			.password("admin@123")
			.name(name)
			.address(address)
			.phone(997654352)
			.__v(1)
			.build();	
	given().log().all()
		.contentType(ContentType.JSON)
		.body(userJson)
	.when()
		.post("/users")
	.then().log().all()
		.statusCode(201);
	
	
	}
	
	
	
	
	
	

}
