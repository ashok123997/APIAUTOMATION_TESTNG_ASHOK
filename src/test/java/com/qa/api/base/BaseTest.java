package com.qa.api.base;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.qa.api.client.RestClient;

import io.restassured.RestAssured;
import io.qameta.allure.restassured.AllureRestAssured;
//@Listeners(ChainTestListener.class)

public class BaseTest {
	protected RestClient restClient;
	
	//*******API Base URLs******//
	protected final static String BASE_URL_GOREST="https://gorest.co.in";
	protected final static String BASE_URL_CONTACTS="https://thinking-tester-contact-list.herokuapp.com";
	protected final static String BASE_URL_REQRES="https://reqres.in";
	protected final static String BASE_URL_BASIC_AUTH="https://the-internet.herokuapp.com";
	protected final static String BASE_URL_PRODUCTS="https://fakestoreapi.com";
	protected final static String BASE_URL_AMADEUSAUTH2="https://test.api.amadeus.com";
	protected final static String BASE_URL_DUMMYJSON="https://dummyjson.com";
	

	
	//*******API Endpoints******//
	protected final static String GOREST_USERS_ENDPOINT="/public/v2/users";
	protected final static String CONTACTS_LOGIN_ENDPOINT="/users/login";
	protected final static String CONTACTS_ENDPOINT="/contacts";
	protected final static String REQRES_ENDPOINT="/api/users";
	protected final static String BASIC_AUTH_ENDPOINT="/basic_auth";
	protected final static String PRODUCT_ENDPOINT="/products";
	protected final static String AMADUES_AUTH2_ENDPOINT="/v1/security/oauth2/token";
	protected final static String DUMMYJSON_ENDPOINT="/products";
	
	@BeforeSuite()
	public void allureSetup()
	{
		  RestAssured.filters(new AllureRestAssured());
	}
	
	@BeforeTest()
	public void setup()
	{
		restClient=new RestClient();
	}
}


