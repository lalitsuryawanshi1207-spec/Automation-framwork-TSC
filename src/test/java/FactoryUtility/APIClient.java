package FactoryUtility;

import io.restassured.RestAssured;
import io.restassured.response.Response;


public class APIClient {
	private static String BASE_URI= "https://myecomapp.com/api";
	private static String COOKIE_NAME= "JSESSIONID";
	
	public static Response getMethod(String endpoint, String sessionId) {
		return RestAssured.given().baseUri(BASE_URI).cookie(COOKIE_NAME,sessionId).contentType("application/json")
				.when().get(endpoint)
				.then().log().ifValidationFails().extract().response();
		
	}
	
	public static Response postMethod(String payload,String endPoint, String sessionID){
		return RestAssured.given().baseUri(sessionID).cookie(COOKIE_NAME,sessionID).contentType("application/json").body(payload)
				.when().post(endPoint)
				.then().log().ifValidationFails().extract().response();
		
	}

}
