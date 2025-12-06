package postAPiTest;
import static io.restassured.RestAssured.given;

import java.io.File;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class PostApiWithbodyTypes {
	@Test
	public void postwithtext() {
		RestAssured.baseURI = "http://postman-echo.com";
		
		String payload = "Hi this is plain text" ;
		
		given().log().all()
			.contentType(ContentType.TEXT)
			.body(payload)
		.when()
			.post("/post")
		.then().log().all()
			.assertThat()
			.statusCode(200);
	};
		
		@Test
		public void postwithjavaScript() {
			RestAssured.baseURI = "http://postman-echo.com";
			
			String payload = "<script>\n"
					+ "function myFunction() {\n"
					+ "  document.getElementById(\"demo\").innerHTML = \"Paragraph changed.\"\n"
					+ "}\n"
					+ "</script>" ;
			
			given().log().all()
				.contentType("application/javascript;charset = utf-8")
				.body(payload)
			.when()
				.post("/post")
			.then().log().all()
				.assertThat()
				.statusCode(200);
		
	}
		@Test
		public void postwithHtml() {
			RestAssured.baseURI = "http://postman-echo.com";
			
			String payload = "@Test\n"
					+ "		public void postwithjavaScript() {\n"
					+ "			RestAssured.baseURI = \"http://postman-echo.com\";\n"
					+ "			\n"
					+ "			String payload = \"<script>\\n\"\n"
					+ "					+ \"function myFunction() {\\n\"\n"
					+ "					+ \"  document.getElementById(\\\"demo\\\").innerHTML = \\\"Paragraph changed.\\\"\\n\"\n"
					+ "					+ \"}\\n\"\n"
					+ "					+ \"</script>\" ;\n"
					+ "			\n"
					+ "			given().log().all()\n"
					+ "				.contentType(\"application/javascript;charset = utf-8\")\n"
					+ "				.body(payload)\n"
					+ "			.when()\n"
					+ "				.post(\"/post\")\n"
					+ "			.then().log().all()\n"
					+ "				.assertThat()\n"
					+ "				.statusCode(200);\n"
					+ "		\n"
					+ "		\n"
					+ "	}" ;
			
			given().log().all()
				.contentType(ContentType.HTML)
				.body(payload)
			.when()
				.post("/post")
			.then().log().all()
				.assertThat()
				.statusCode(200);
		
	}
		@Test
		public void postwithXML() {
			RestAssured.baseURI = "http://postman-echo.com";
			
			String payload = "<dependency>\n"
					+ "			<groupId>io.rest-assured</groupId>\n"
					+ "			<artifactId>rest-assured</artifactId>\n"
					+ "			<version>5.5.6</version>\n"
					+ "		</dependency>" ;
			
			given().log().all()
				.contentType("application/xml;charset =utf-8")
				.body(payload)
			.when()
				.post("/post")
			.then().log().all()
				.assertThat()
				.statusCode(200);
		
	}
		@Test
		public void postwithFormData() {
			RestAssured.baseURI = "http://postman-echo.com";
			
			
			given().log().all()
				.contentType(ContentType.MULTIPART)
				.multiPart("name","madhu")
				.multiPart("resume",new File("./sdet_resume.doc"))
			.when()
				.post("/post")
			.then().log().all()
				.assertThat()
				.statusCode(200);
		
	}
		@Test
		public void postwithBinaryImage() {
			RestAssured.baseURI = "http://postman-echo.com";
			
			
			given().log().all()
				.contentType("image/jpeg")
				.body(new File("/Users/madhugannu/Downloads/reading.jpeg"))
			.when()
				.post("/post")
			.then().log().all()
				.assertThat()
				.statusCode(200);
		
	}
		@Test
		public void postwithBinarydocument() {
			RestAssured.baseURI = "http://postman-echo.com";
			
			given().log().all()
				.contentType("application/msword")
				.body(new File("/Users/madhugannu/Downloads/sdet_resume.doc"))
			.when()
				.post("/post")
			.then().log().all()
				.assertThat()
				.statusCode(200);
		
	}
		@Test
		public void postwithBinaryExcel() {
			RestAssured.baseURI = "http://postman-echo.com";
			
			given().log().all()
				.contentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
				.body(new File("/Users/madhugannu/Downloads/sample.xlsx"))
			.when()
				.post("/post")
			.then().log().all()
				.assertThat()
				.statusCode(200);
		
	}
		
	@Test
	public void postwithURLEncoded() {
		
	Response res =	RestAssured.given()
					.baseUri("https://accounts.spotify.com")
					.contentType(ContentType.URLENC)
					.formParam("grant_type", "client_credentials")
					.formParam("client_id", "601ca39a767142249b58b120c703de1f")
					.formParam("client_secret", "0f7387a4ed6e413dbfa9537b1accce4f")
				.when()
					.post("/api/token");
				
	String accessToken =res.jsonPath().getString("access_token");
	System.out.println(accessToken);
	
			}		
	
	
	
	
	
	
	
}
