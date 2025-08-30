package com.qa.api.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.response.Response;

public class JsonUtil {
	private static ObjectMapper objectmapper=new ObjectMapper();
	//target class is the pojo class 
	public static <T> T deserilize(Response response, Class<T> targetClass) 
	{
		try {
			return objectmapper.readValue(response.getBody().asString(),targetClass);
		} catch (Exception e) {
			throw new RuntimeException("Deserialization is failed..."+targetClass.getName());
		}
	}

}
