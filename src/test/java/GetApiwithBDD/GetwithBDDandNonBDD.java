package GetApiwithBDD;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetwithBDDandNonBDD {
	@Test
	public void getsingleUser() {
		
	RestAssured.baseURI = "https://gorest.co.in";
	Response response =	given().log().all()
		.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
		.when().log().all()
			.get("/public/v2/users/8140591");
		response.prettyPrint();
		System.out.println("status code is "+ response.statusCode()) ;
		System.out.println("status Line is "+ response.statusLine()) ;
		Assert.assertEquals(response.statusCode(),200);
		Assert.assertEquals(response.statusLine(), "HTTP/1.1 200 OK");
		JsonPath js = response.jsonPath();
		 int userId = js.getInt("id");
		 System.out.println("user id is " + userId) ;
		 Assert.assertEquals(js.getInt("id"), 8140591);
		 String userName = js.getString("name");
		 Assert.assertEquals(js.getString("name"), "Pres. Nanda Malik");
		System.out.println("user name is " + userName);
		
		
		
		
		
		
		
		
	}
}
