package com.qa.api.contacts.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.contactCredentials;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class contactsAPITest extends BaseTest {
	private String tokenId;
	@BeforeMethod
	public void getToken()
	{
		contactCredentials cred=contactCredentials.builder()
		.email("ashok123@example.com")
		.password("Password@123")
		.build();
		Response response=restClient.post(BASE_URL_CONTACTS, CONTACTS_LOGIN_ENDPOINT, cred, null, null, AuthType.NO_AUTH, ContentType.JSON);
		tokenId=response.jsonPath().getString("token");
		System.out.println("token====>"+tokenId);
		ConfigManager.set("bearertoken", tokenId);
		
	}
	
	@Test
	public void getAllContactsAPI()
	{
		
		Response response=restClient.get(BASE_URL_CONTACTS, CONTACTS_ENDPOINT, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("firstName"),"John");
	}
	

}
