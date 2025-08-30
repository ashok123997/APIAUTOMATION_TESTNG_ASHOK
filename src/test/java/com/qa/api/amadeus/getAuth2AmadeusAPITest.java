package com.qa.api.amadeus;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class getAuth2AmadeusAPITest extends BaseTest {
	
	@BeforeMethod
	public void getAccessTokenAuth2()
	{
		Response response=restClient.post(BASE_URL_AMADEUSAUTH2, AMADUES_AUTH2_ENDPOINT, ConfigManager.get("grandtype"), ConfigManager.get("clientid"), ConfigManager.get("clientsecret"), ContentType.URLENC);
	    response.prettyPrint();
	    String accesstoken=response.jsonPath().getString("accesstoken");
	    ConfigManager.set("bearertoken",accesstoken);
	}

	@Test
	public void getAmaduesFlightdetails()
	{
		Response response=restClient.get(BASE_URL_AMADEUSAUTH2, AMADUES_AUTH2_ENDPOINT, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		response.prettyPrint();
	}
}
