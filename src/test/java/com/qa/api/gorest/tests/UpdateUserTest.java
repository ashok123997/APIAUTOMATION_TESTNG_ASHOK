package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.userClass;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateUserTest extends BaseTest {
	
	@Test
	public void updateUserTest() {
	//1.create a user-post
		userClass  user=new userClass(null,"ashok",StringUtils.getRandomEmailId(),"male","active");
	    Response response=restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		String UserId=response.jsonPath().getString("id");
		System.out.println("user id======>"+UserId);
	//2. get	
		Response responseget=restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT+"/"+UserId, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(responseget.jsonPath().getString("id"), UserId);
		Assert.assertTrue(responseget.statusLine().contains("OK"));
	//3. update user
		user.setName("Prakash");
		user.setStatus("inactive");
		Response responseput=restClient.put(BASE_URL_GOREST, GOREST_USERS_ENDPOINT+"/"+UserId, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(responseput.jsonPath().getString("name"), "Prakash");
		Assert.assertEquals(responseput.jsonPath().getString("status"), "inactive");
		Assert.assertEquals(responseput.jsonPath().getString("id"), UserId);
		
	//4. get	
		 responseget=restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT+"/"+UserId, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		 Assert.assertEquals(responseget.jsonPath().getString("id"), UserId);
		 Assert.assertTrue(responseget.statusLine().contains("OK"));
		 Assert.assertEquals(responseget.jsonPath().getString("name"), "Prakash");
		 Assert.assertEquals(responseget.jsonPath().getString("status"), "inactive");
	}
}
