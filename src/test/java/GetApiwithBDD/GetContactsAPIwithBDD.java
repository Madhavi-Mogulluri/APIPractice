package GetApiwithBDD;
import static io.restassured.RestAssured.*;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GetContactsAPIwithBDD {
	@Test
	public void getAllcontacts() {
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com/";
	given().log().all()
				.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODk5ZGIwM2FlMzk1MjAwMTUwMzFlNGMiLCJpYXQiOjE3NTg1NjMyNDB9.ft5rbg3HGAxLf7EWDgBHJiRzuJnJ-dI2czDfex5wG5A")
			.when().log().all()
				.get("/contacts")
			.then().log().all()
				.assertThat()
				.statusCode(200)
				.and()
				.contentType(ContentType.JSON);	
	}
	@Test
	public void authTest() {
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com/";
	String errormesg = given().log().all()
				.header("Authorization","Bearer --m")
			.when().log().all()
				.get("/contacts")
			.then().log().all()
				.extract()
				.path("error");
	System.out.println(errormesg);
	
Assert.assertEquals(errormesg, "Please authenticate.");
}
	@Test
	public void withnonBDD() {
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com/";
	RequestSpecification request = given();
	request.header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODk5ZGIwM2FlMzk1MjAwMTUwMzFlNGMiLCJpYXQiOjE3NTg2NDM0Mjd9.FCsdamaecmGzZsm1WrDlcypFadszMLUQviRfvzFn-WI\n"
			+ "");
	Response response =	request.get("/contacts");
	
	int statuscode = response.statusCode();
	System.out.println(statuscode);
	String statusLine = response.statusLine();
	System.out.println(statusLine);
		//response.prettyPrint();
	List<Header> headers = response.headers().asList();
		System.out.println(headers.size());
		
		for(Header e : headers) {
			System.out.println(e);
		}
		
}
}