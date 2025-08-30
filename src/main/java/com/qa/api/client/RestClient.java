package com.qa.api.client;

import java.io.File;
import java.util.Base64;
import java.util.Map;

import com.qa.api.constants.AuthType;
import com.qa.api.exceptions.APIException;
import com.qa.api.manager.ConfigManager;
import static io.restassured.RestAssured.expect;
import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RestClient {
	// define response specs:

	private ResponseSpecification responseSpec200 = expect().statusCode(200);
	private ResponseSpecification responseSpec201 = expect().statusCode(201);
	private ResponseSpecification responseSpec204 = expect().statusCode(204);
	private ResponseSpecification responseSpec200or201 = expect().statusCode(anyOf(equalTo(200), equalTo(201)));
	private ResponseSpecification responseSpec200or404 = expect().statusCode(anyOf(equalTo(200), equalTo(404)));

	private RequestSpecification setupRequest(String baseUrl, AuthType authType, ContentType contentType) {
		RequestSpecification request = RestAssured.given().log().all().baseUri(baseUrl).contentType(contentType)
				.accept(contentType);

		switch (authType) {
		case BEARER_TOKEN:
			request.header("Authorization", "Bearer" + " " + ConfigManager.get("bearertoken"));
			break;

		case OAUTH2:
			request.header("OAUTH2", "Bearer" + "some token");
			break;

		case BASIC_AUTH:
			request.header("Authorization", "Basic" + " " + generateBasicAuthToken());
			break;

		case API_KEY:
			request.header("API_KEY", "Bearer" + "some token");
			break;

		case NO_AUTH:
			System.out.println("no auth required");
			break;

		default:
			System.out.println("invalid auth");
			throw new APIException("invalid auth");

		}

		return request;
	}

	private String generateBasicAuthToken() {
		String credentials = ConfigManager.get("basicauthusername") + ":" + ConfigManager.get("basicauthpassword");
		return Base64.getEncoder().encodeToString(credentials.getBytes());
	}

	private void applyParam(RequestSpecification request, Map<String, String> queryparams,
			Map<String, String> pathparams) {
		if (queryparams != null) {
			request.queryParams(queryparams);
		}
		if (pathparams != null) {
			request.pathParams(pathparams);
		}
	}
//CRUD

	// get:
	/**
	 * 
	 * @param baseUrl
	 * @param endPoint
	 * @param queryparams
	 * @param pathparams
	 * @param authType
	 * @param contentType
	 * @return get API call response
	 */
	public Response get(String baseUrl, String endPoint, Map<String, String> queryparams,
			Map<String, String> pathparams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setupRequest(baseUrl, authType, contentType);
		applyParam(request, queryparams, pathparams);
		Response response = request.get(endPoint).then().spec(responseSpec200or404).extract().response();
		response.prettyPrint();
		return response;

	}

	// POST
	public <T> Response post(String baseUrl, String endPoint, T body, Map<String, String> queryparams,
			Map<String, String> pathparams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setupRequest(baseUrl, authType, contentType);
		applyParam(request, queryparams, pathparams);
		Response response = request.body(body).post(endPoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		return response;
	}

	// overload- for jsonfile
	public Response post(String baseUrl, String endPoint, File file, Map<String, String> queryparams,
		Map<String, String> pathparams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setupRequest(baseUrl, authType, contentType);
		applyParam(request, queryparams, pathparams);
		Response response = request.body(file).post(endPoint).then().spec(responseSpec200or201).extract().response();
		response.prettyPrint();
		return response;
	}

	// overload for Auth2.0
	public Response post(String baseUrl, String endPoint, String grant_type, String client_id, String client_secret,
			ContentType contentType) {
		Response response = RestAssured.given().contentType(contentType).formParam(grant_type).formParam(client_id)
				.formParam(client_secret).post(baseUrl + endPoint);
		response.prettyPrint();
		return response;

	}

	public <T> Response put(String baseUrl, String endPoint, T body, Map<String, String> queryparams,
			Map<String, String> pathparams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setupRequest(baseUrl, authType, contentType);
		applyParam(request, queryparams, pathparams);
		Response response = request.body(body).put(endPoint).then().spec(responseSpec200).extract().response();
		response.prettyPrint();
		return response;
	}

	public <T> Response patch(String baseUrl, String endPoint, T body, Map<String, String> queryparams,
			Map<String, String> pathparams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setupRequest(baseUrl, authType, contentType);
		applyParam(request, queryparams, pathparams);
		Response response = request.body(body).patch(endPoint).then().spec(responseSpec200).extract().response();
		response.prettyPrint();
		return response;
	}

	public <T> Response delete(String baseUrl, String endPoint, Map<String, String> queryparams,
			Map<String, String> pathparams, AuthType authType, ContentType contentType) {
		RequestSpecification request = setupRequest(baseUrl, authType, contentType);
		applyParam(request, queryparams, pathparams);
		Response response = request.delete(endPoint).then().spec(responseSpec204).extract().response();
		response.prettyPrint();
		return response;
	}
}
