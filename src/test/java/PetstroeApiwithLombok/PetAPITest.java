package PetstroeApiwithLombok;
import static io.restassured.RestAssured.*;

import java.util.Arrays;
import java.util.List;
import PetstroeApiwithLombok.PetPojo.Tag;

import org.testng.Assert;
import org.testng.annotations.Test;


import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;


public class PetAPITest {
	
	@Test
	public void createpet() {
	
	baseURI = "https://petstore.swagger.io";
	// create the object for category and tag to supply for the pet Object
	
	PetPojo.Category category =  new PetPojo.Category(2001, "labrodor");
	
	PetPojo.Tag	tag1 = new PetPojo.Tag(4, "Blue");
	PetPojo.Tag	tag2 = new PetPojo.Tag(5, "Blue");
	List<Tag> tags = Arrays.asList(tag1,tag2);
	List<String> photoUrls = Arrays.asList("https:dog1.com","https://dog2.com");
	
	
	PetPojo pet = new PetPojo(5,"bobby","avilable",photoUrls,category,tags);
	
	given().log().all()
		.contentType(ContentType.JSON)
		.body(pet)
	.when()
		.post("/v2/pet")
	.then().log().all()
		.assertThat()
			.statusCode(200);
	
}
	@Test
	public void createpetwithAssertions() {
	
	baseURI = "https://petstore.swagger.io";
	// create the object for category and tag to supply for the pet Object
	
	PetPojo.Category category =  new PetPojo.Category(2001, "labrodor");
	
	PetPojo.Tag	tag1 = new PetPojo.Tag(4, "Blue");
	PetPojo.Tag	tag2 = new PetPojo.Tag(5, "Blue");
	List<Tag> tags = Arrays.asList(tag1,tag2);
	List<String> photoUrls = Arrays.asList("dog1.png","dog2.jpg");
	
	
	PetPojo pet = new PetPojo(5,"bobby","avilable",photoUrls,category,tags);
	
	Response response = given().log().all()
		.contentType(ContentType.JSON)
		.body(pet)
	.when()
		.post("/v2/pet");
	JsonPath js =response.jsonPath();
	
	Assert.assertEquals(js.getInt("id"),pet.getId());
	Assert.assertEquals(js.getString("name"),pet.getName());
	Assert.assertEquals(js.getString("status"),pet.getStatus());
	Assert.assertEquals(js.getInt("category.id"),category.getId());
	Assert.assertEquals(js.getList("photoUrls"),pet.getPhotoUrls());
	Assert.assertEquals(js.getInt("tags[0].id"),pet.getTags().get(0).getId());
	
	for(int i =0;i<tags.size();i++) {
		Assert.assertEquals(js.getInt("tags["+i+"].id"),pet.getTags().get(i).getId());
		Assert.assertEquals(js.getString("tags["+i+"].name"),pet.getTags().get(i).getName());
	}
	
}
	
	

	@Test
	public void createpetwithLombok() {
	
	baseURI = "https://petstore.swagger.io";
	// create the object with lombok for category and tag to supply for the pet Object
	
	PetPojo.Category category =  PetPojo.Category.builder()
		.id(2002)
		.name("labrador")
		.build();
	
	PetPojo.Tag	tag1 = PetPojo.Tag.builder()
		.id(6)
		.name("black")
		.build();
	PetPojo.Tag	tag2 = PetPojo.Tag.builder()
			.id(7)
			.name("black")
			.build();
	
	List<Tag> tags = Arrays.asList(tag1,tag2);
	List<String> photoUrls = Arrays.asList("dog1.png","dog2.jpg");
	
	
	PetPojo pet = PetPojo.builder()
					.id(2003)
					.name("bobby")
					.category(category)
					.tags(tags)
					.status("available")
					.photoUrls(photoUrls)
					.build();
	given().log().all()
		.contentType(ContentType.JSON)
		.body(pet)
	.when()
		.post("/v2/pet")
	.then().log().all()
		.assertThat()
			.statusCode(200);
	
}
}