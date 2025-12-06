package GetApiwithBDD;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

import io.restassured.response.Response;

public class getUserwithPathandQeryParam {
	
	@Test
	public void getAllUsers() {
		
		RestAssured.baseURI = "https://gorest.co.in";
	Response response = given().log().all()
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
			.queryParam("name", "Aruna Gandhi")
			.queryParam("id","8140598")
		.when().log().all()
			.get("/public/v2/users");
		response.prettyPrint();
		
	

}
	@Test
	public void getAllUserswithHashmap() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		Map<String,String> queryparams = new HashMap<String, String>();
		queryparams.put("name","Aruna Gandhi");
		queryparams.put("id","8140598");
		
		
		Response response = given().log().all()
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
			.queryParams(queryparams)
		.when().log().all()
			.get("/public/v2/users");
		response.prettyPrint();
		
	

}
	@Test
	public void getAllUserswithHashmappathparam() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		Map<String,String> queryparams = new HashMap<String, String>();
		queryparams.put("name","Aruna Gandhi");
		queryparams.put("id","8140598");
		Map<String,String> pathparams = new HashMap<String, String>();
		pathparams.put("version", "v2");
		pathparams.put("endpoint", "users");
		Response response = given().log().all()
			.header("Authorization","Bearer 5bae82255d8dd3e8bb494800c89517bf992e712eb996533c5e5eebea98d2caf2")
			.queryParams(queryparams)
			.pathParams(pathparams)
		.when().log().all()
			.get("/public/{version}/{endpoint}");
		response.prettyPrint();
		
	

}
	
}