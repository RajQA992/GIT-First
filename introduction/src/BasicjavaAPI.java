import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.payload;

public class BasicjavaAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//validate if add place api is working
		//Given-all input, 
		//When-submit the api--resource , http method
		// Then-validate the response
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(payload.Addplace()).when().post("maps/api/place/add/json")
		.then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP"))
		.header("server", "Apache/2.4.52 (Ubuntu)");
		
		//add place >update place with new address>get place to validate if new address is present in response
		
		

	}

}
