package fakestoreAPI;
import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;
import java.util.Map;

public class FakestoreAPIwithJayway {
	@Test
	public void getAllProducts() {
		
		baseURI ="https://fakestoreapi.com";
		
	Response response =	given()
			.when()
				.get("/products");
		
	// response.prettyPrint();
		//this response should be converted as string and give to read
	String resBody = response.body().asString();
		
	ReadContext ctx = JsonPath.parse(resBody);
		List<Integer> allIds = ctx.read("$[*].id");
		System.out.println(allIds);
		
		List<Number> rate = ctx.read("$[*].rating.rate");
		System.out.println(rate);
		
		List<String> category = ctx.read("$[?(@.price>500)].category");
		System.out.println(category);
		
		List<Map<String,Object>> highpriceproducts = ctx.read("$[?(@.price>500)].['title','id']");
		
		for(Map<String,Object> e :highpriceproducts) {
			int id = (Integer)e.get("id");
			String title = (String)e.get("title");
			System.out.println(id);
			System.out.println(title);
			System.out.println("====");
		}
		//strats with
	List<String> image =ctx.read("$[?(@.title =~ /^Mens Casual Premium.*/i)].image");
		
		System.out.println(image);
		
	//ends with
		List<String> endswithid =ctx.read("$[?(@.description =~ /.*three-button placket.$/i)].id");
		System.out.println(endswithid);
	}
	

}
