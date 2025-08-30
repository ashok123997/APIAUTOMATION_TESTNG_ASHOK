package com.qa.api.utils;

import java.util.List;
import java.util.Map;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;

import io.restassured.response.Response;

public class JsonPathUtils {
	private static ReadContext context;

	private static void readContext(Response response) {
		String getResponse = response.getBody().asString();
		context = JsonPath.parse(getResponse);
	}

	public static <T> T read(Response response, String Jsonpath) {
		readContext(response);
		return context.read(Jsonpath);

	}

	public static <T> List<T> readAsList(Response response ,String Jsonpath)
	{
		readContext(response);
		return context.read(Jsonpath);
	}
	
	public static <T>List<Map<String,T>> readAsMap(Response response, String Jsonpath)
	{
		readContext(response);
		return context.read(Jsonpath);
	}
}
