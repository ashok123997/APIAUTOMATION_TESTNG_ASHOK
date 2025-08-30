package com.qa.api.gorest.tests;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GetUserTest extends BaseTest {

	@Test
	public void getAlluser()
	{
		Response response=restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
	  Assert.assertTrue(response.statusLine().contains("OK"));
	}
	
	@Test
	public void getUserwithQueryParam() {
		
		Map<String, String>queryparam=new HashMap<>();
		queryparam.put("gender", "female");
		queryparam.put("status", "active");
		restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, queryparam, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		
	}
	
	@Test
	public void getUserwithPathParam()
	{
		Map<String, String>pathaParam=new HashMap<>();
		pathaParam.put("id","8011434");
		Response response=restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, null, pathaParam, AuthType.BEARER_TOKEN, ContentType.JSON);
		 Assert.assertTrue(response.statusLine().contains("OK"));
	}
}
