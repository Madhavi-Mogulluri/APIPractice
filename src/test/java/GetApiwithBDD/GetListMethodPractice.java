package GetApiwithBDD;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured. *;

import java.util.List;

import  io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetListMethodPractice {
	@Test
	public void getAllUsers() {
		
		RestAssured.baseURI = "https://gorest.co.in";
	Response response = given().log().all()
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
		.when().log().all()
			.get("/public/v2/users");
		response.prettyPrint();
		
	JsonPath js = response.jsonPath();
	List<Integer>  idList = js.getList("id");
	System.out.println(idList);
	List<String> nameList =	js.getList("name");
		System.out.println(nameList);
		for(String e : nameList) {
			System.out.println(e);
			Assert.assertNotNull(e);
		}
		
		
		
		
		
		
		
		
		
		
		
	}


}
