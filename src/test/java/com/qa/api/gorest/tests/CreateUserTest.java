package com.qa.api.gorest.tests;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.base.BaseTest;
import com.qa.api.constants.AppConstant;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.userClass;
import com.qa.api.utils.CSVreader;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateUserTest extends BaseTest {
//	@DataProvider
//	public Object[][] getUserData() {
//		return new Object[][] { { "ashok", "male", "active" }, { "prakash", "male", "inactive" },
//				{ "ovi", "female", "active" } };
//
//	}
@DataProvider
public Object[][] getExcelUserData()
{
	return CSVreader.readData(AppConstant.CREATE_USER_SHEETNAME);
}


	@Test(dataProvider = "getExcelUserData")
	public void createUserTest(String name, String gender, String status) {
		String emailId = StringUtils.getRandomEmailId();
		userClass user = new userClass(null, name, emailId, gender, status);
		Response response = restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, user, null, null,
				AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("name"), name);
		Assert.assertEquals(response.jsonPath().getString("gender"), gender);
		Assert.assertEquals(response.jsonPath().getString("status"), status);
		Assert.assertNotNull(response.jsonPath().getString("id"));
		String userid = response.jsonPath().getString("id");
		// ChainTestListener.log("id is:"+ userid);
	}

	@Test
	public void createUserWithJsonString() {
		String emailId = StringUtils.getRandomEmailId();
		String userJson = "{\r\n" + "\"name\": \"prakash\",\r\n" + "\"email\": \"" + emailId + "\",\r\n"
				+ "\"gender\": \"male\",\r\n" + "\"status\": \"active\"\r\n" + "}";
		Response response = restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, userJson, null, null,
				AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("name"), "prakash");
		Assert.assertNotNull(response.jsonPath().getString("id"));
	}

	@Test
	public void creteUserwithJsonFile() throws IOException {
		String emailId = StringUtils.getRandomEmailId();
		System.out.println(emailId);
		String rawJson = new String(Files.readAllBytes(Paths.get("./src/test/resources/jsons/user.json")));
		String updatedJson = rawJson.replace("{{email}}", emailId);
		// File userFile=new File("./src/test/resources/jsons/user.json");
		Response response = restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, updatedJson, null, null,
				AuthType.BEARER_TOKEN, ContentType.JSON);
		Assert.assertEquals(response.jsonPath().getString("name"), "Ashok");
		Assert.assertNotNull(response.jsonPath().getString("id"));
	}

}
