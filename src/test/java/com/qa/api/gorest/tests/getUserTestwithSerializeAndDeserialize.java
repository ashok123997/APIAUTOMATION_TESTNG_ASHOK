package com.qa.api.gorest.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.userClass;
import com.qa.api.utils.JsonUtil;
import com.qa.api.utils.StringUtils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class getUserTestwithSerializeAndDeserialize extends BaseTest {

	@Test
	public void validateUserTest()
	{
		//post-createUser
		userClass user=new userClass(null,"Test",StringUtils.getRandomEmailId(),"male","active");//serialization
		Response response=restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		int id=response.jsonPath().getInt("id");
		
		//get-getuser
		Response Getresponse=restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT+"/"+id, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
		//Deserialization
//		ObjectMapper objectmapper=new ObjectMapper();
//		try {
//			userClass userdata=objectmapper.readValue(response.getBody().asString(), userClass.class);
//			System.out.println(userdata.getName());
//		} catch (Exception e) {
//			
//			e.printStackTrace();
//		}
		userClass ussr=JsonUtil.deserilize(Getresponse, userClass.class);//find the generic method where deserialization happen 
		System.out.println(ussr.getId().equals(id));
		System.out.println(ussr.getName().equals(user.getName()));
		System.out.println(ussr.getEmail().equals(user.getEmail()));
		System.out.println(ussr.getGender().equals(user.getGender()));
		System.out.println(ussr.getStatus().equals(user.getStatus()));
		Assert.assertEquals(ussr.getId(), id);
		Assert.assertEquals(ussr.getName(),user.getName());
		Assert.assertEquals(ussr.getEmail(),user.getEmail());
		Assert.assertEquals(ussr.getGender(),user.getGender());
		Assert.assertEquals(ussr.getStatus(),user.getStatus());
		
	}
}
