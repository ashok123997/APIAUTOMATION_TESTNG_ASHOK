package com.qa.api.utils;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

public class  schemaValidatorUtils {

	public static boolean schemaValidator(Response response, String schemaFileName) {
		try {
			response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath(schemaFileName));
			System.out.println("JsonSchema Validation passed.." + schemaFileName);
			return true;

		} catch (Exception e) {
			System.out.println("JsonSchema validation failed..." + schemaFileName);
			return false;
		}
	}

}
