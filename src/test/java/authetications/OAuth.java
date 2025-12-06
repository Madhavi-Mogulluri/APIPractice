package authetications;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;
public class OAuth {
	
	String token;
	
	@Test
	public void getAccessToken() {
	Response res =	given()
			.baseUri("https://accounts.spotify.com")
			.contentType(ContentType.URLENC)
			.formParam("grant_type", "client_credentials")
			.formParam("client_id", "601ca39a767142249b58b120c703de1f")
			.formParam("client_secret", "0f7387a4ed6e413dbfa9537b1accce4f")
		.when()
			.post("/api/token");
	
	res.prettyPrint();
	JsonPath js =res.getBody().jsonPath();
	token =js.getString("access_token");
	
	System.out.println(token);
	
	}
	
	@Test
	public void getAnAlbum() {
		
		Map<String,String> pathparams = new HashMap<String,String>();
			pathparams.put("version","v1");
			pathparams.put("type", "albums");
		
		given().log().all()
			.baseUri("https://api.spotify.com")
			.auth().oauth2(token)
			.pathParams(pathparams)
		.when()
			.get("/{version}/{type}/4aawyAB9vmqN3uQ7FjRGTy")
		.then().log().all()
			.statusCode(200);
	}

}
