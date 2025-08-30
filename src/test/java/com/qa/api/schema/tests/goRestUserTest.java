package com.qa.api.schema.tests;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.utils.schemaValidatorUtils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class goRestUserTest extends BaseTest{
//	RestAssured.baseURI = "https://dummyjson.com/";
//	given().log().all().header("Authorization", "Bearer " + token).header("Content-Type", "application/json").when()
//			.get("products").then().assertThat().statusCode(200)
//			.body(matchesJsonSchemaInClasspath("schema/jsonSchema.json"));
	String token;
	@BeforeTest
	public void createAuthwithvar() {

		RestAssured.baseURI = "https://dummyjson.com/";
		Map<String, String> body = new HashMap<>();
		body.put("username", "emilys");
		body.put("password", "emilyspass");

		Response response = given().header("Content-Type", "application/json").body(body).when().post("auth/login");
		token = response.jsonPath().getString("accessToken");
		System.out.println("token id is===>" + token);
		ConfigManager.set("bearertoken", "Bearer "+token);

	}

	@Test
	public void schemaValidation()
	{
		Response response=restClient.get(BASE_URL_DUMMYJSON, DUMMYJSON_ENDPOINT, null, null, AuthType.BEARER_TOKEN, ContentType.ANY);
		Assert.assertTrue(schemaValidatorUtils.schemaValidator(response, "schema/jsonSchema.json"));
		
	}
}


