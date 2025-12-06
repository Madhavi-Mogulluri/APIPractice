package sslCertification;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;

import static io.restassured.RestAssured.*;

public class SSLTest {
	
	
	@Test
	public void sslcertificationTest() {
		
		given().log().all()
			.baseUri("https://untrusted-root.badssl.com/")
			.relaxedHTTPSValidation()
		.when()
			.get()
		.then().log().all()
			.assertThat()
				.statusCode(200);

	}
	
	@Test
	public void sslcertificationTestusingConfig() {
		RestAssured.config = RestAssuredConfig.config()
									.sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation());
		given().log().all()
			.baseUri("https://untrusted-root.badssl.com/")
			
		.when()
			.get()
		.then().log().all()
			.assertThat()
				.statusCode(200);

	}
	
	
	
	
	
	
}
