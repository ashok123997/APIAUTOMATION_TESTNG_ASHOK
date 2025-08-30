package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.userClass;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class DeleteUserTest extends BaseTest {
	
	@Test
	public void deleteuser()
	{
		//1. create user
		
		userClass user=new userClass(null,"John", StringUtils.getRandomEmailId(),"male","active");
		Response response=restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		String userid=response.jsonPath().getString("id");
		Assert.assertEquals(response.jsonPath().getString("id"),userid);
		//Assert.assertTrue(response.statusLine().contains("OK"));
		
		//2. get user
		
		Response responseget=restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT+"/"+userid, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(responseget.jsonPath().getString("id"),userid);
		System.out.println("userid ===>"+userid);
		
		//3. delete user
		
		Response responsedelete=restClient.delete(BASE_URL_GOREST, GOREST_USERS_ENDPOINT+"/"+userid, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertTrue(responsedelete.statusLine().contains("No Content"));
		
		//4. get user
		responseget=restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT+"/"+userid, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(responseget.statusCode(),404);
		Assert.assertTrue(responseget.statusLine().contains("Not Found"));
		Assert.assertEquals(responseget.jsonPath().getString("message"), "Resource not found");
	}

}
