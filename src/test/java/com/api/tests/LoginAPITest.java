package com.api.tests;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;

import com.api.pojo.UserCredentials;

import io.restassured.http.ContentType;

public class LoginAPITest {
	
	@Test
	public void loginAPITest()
			{
				UserCredentials userCredentials=new UserCredentials("iamfd","password");
				given()
				.baseUri("http://64.227.160.186:9000/v1")
				.and()
				    .contentType(ContentType.JSON)
				.and()
				    .accept(ContentType.JSON)
				 .body(userCredentials)  
				    .log().uri() // log only the uri of the request
				    .log().method() // logs the request http method
				    .log().body() // logs the request body
				    .log().headers() // logs the request headers
				.when()
					.post("login")	
				.then()
				.log().all()
				.statusCode(200).and()
				.body("message", equalTo("Success"))
				.and()
				.body("data.token", notNullValue())
				.body(matchesJsonSchemaInClasspath("responseSchema/loginAPIResponseSchema.json"))
				
				.and()
				.time(lessThan(1500L))
				.body("data.token", notNullValue())
				.extract().response();

				
			}

}
