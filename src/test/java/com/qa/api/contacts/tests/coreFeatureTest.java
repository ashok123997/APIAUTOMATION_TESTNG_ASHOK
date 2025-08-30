package com.qa.api.contacts.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;
import com.qa.api.pojo.coreFeatureLOMBOK;
import com.qa.api.pojo.coreFeaturePOJO;
import com.qa.api.pojo.desearilization;
import com.qa.api.pojo.desearlizationLombok;
import com.qa.api.pojo.petStoreComplexPOJO;
import com.qa.api.pojo.productsPOJO;
import com.qa.api.pojo.petStoreComplexPOJO.Category.CategoryBuilder;
import com.qa.api.pojo.petStoreComplexPOJO.Tag;

import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.config.SSLConfig;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.MatcherAssert.assertThat;
import java.io.File;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import com.jayway.jsonpath.ReadContext;

public class coreFeatureTest {

	String token;

	@Test
	public void getAllContact() {

		// RestAssured.baseURI="https://thinking-tester-contact-list.herokuapp.com/";

		given()
				// .header("Authorization"," Bearer
				// eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODgyM2ZlNTk3NTdlZjAwMTVmODI2YTgiLCJpYXQiOjE3NTM2ODg5MDF9.ZC6gbvqqbe_pMMGx_2hsANWnNjyQ7XFMO-5sVSs6qVI")
				.when().get("https://fakestoreapi.com/products").then().assertThat().statusCode(200).log().all();

	}

	@Test
	public void createAuth() {
		RestAssured.baseURI = "https://dummyjson.com/";//

		Map<String, String> body = new HashMap<>();
		body.put("username", "emilys");
		body.put("password", "emilyspass");

		given().header("Content-Type", "application/json").body(body).when().post("auth/login").then().assertThat()
				.statusCode(200).log().all();

	}

	@BeforeTest
	public void createAuthwithvar() {

		RestAssured.baseURI = "https://dummyjson.com/";
		Map<String, String> body = new HashMap<>();
		body.put("username", "emilys");
		body.put("password", "emilyspass");

		Response response = given().header("Content-Type", "application/json").body(body).when().post("auth/login");
		token = response.jsonPath().getString("accessToken");
		System.out.println("token id is===>" + token);

	}

	@Test
	public void getAllProduct() {
		RestAssured.baseURI = "https://dummyjson.com/";
		Response response1 = given().log().all().header("Authorization", "Bearer " + token)
				.header("Content-Type", "application/json").when().get("products");
		int statuscode = response1.statusCode();
		response1.prettyPrint();
		// response1.body(matchesJsonSchemaInClasspath(""));
		if (statuscode == 200) {
			System.out.println("passed");
		}

		// System.out.println(response1.getBody().asString());
	}

	@Test
	public void allProductSchemaValidation() {
		RestAssured.baseURI = "https://dummyjson.com/";
		given().log().all().header("Authorization", "Bearer " + token).header("Content-Type", "application/json").when()
				.get("products").then().assertThat().statusCode(200)
				.body(matchesJsonSchemaInClasspath("schema/jsonSchema.json"));

		// System.out.println(response1.getBody().asString());
	}

	@Test
	public void allProductSchemaValidationwithOtherApproach() {
		RestAssured.baseURI = "https://dummyjson.com/";
		Response response2 = given().log().all().header("Authorization", "Bearer " + token)
				.header("Content-Type", "application/json").when().get("products").then().assertThat().statusCode(200)
				.extract().response();
		File schemafile = new File("src/test/resources/schema/jsonSchema.json");
		assertThat("schema validation failed", response2.getBody().asString(), matchesJsonSchema(schemafile));
		// assertThat("Schema validation failed", response.getBody().asString(),
		// matchesJsonSchema(schemaFile));
		response2.prettyPrint();

		// System.out.println(response1.getBody().asString());
	}

	@Test
	public void getProductByPathParam() {
		RestAssured.baseURI = "https://dummyjson.com/";
		given().header("Content-Type", "application/json").header("Authorization", "Bearer " + token)
				.pathParam("pathparam", "2").when().get("/products/{pathparam}").then().assertThat().statusCode(200)
				.log().all();

	}

	@Test
	public void getProductByQueryParam() {
		RestAssured.baseURI = "https://dummyjson.com/";
		// https://dummyjson.com/products/search?q=phone
		Response response4 = given().header("Content-type", "application/json")
				.header("Authorization", "Bearer " + token).queryParam("q", "phone").when().get("products/search");
		response4.prettyPrint();
		response4.getStatusCode();
	}
//***********************POST CALL*****************************************************************
//	f314c951bd87e39f6328a2b861ddf5233d9aab5504de7dbe992cb6baaafb4fdd
	// https://gorest.co.in/public/v2/users
	/*
	 * / body-{ "name": "Ashok", "gender": "male", "email": "ashok123@example.com",
	 * "status": "active" }
	 */
	// header= application/json

	@Test
	public void postReqwithHasMap() {
		RestAssured.baseURI = "https://gorest.co.in/";

		Map<String, String> body = new HashMap<>();
		body.put("name", "ashok");
		body.put("gender", "male");
		body.put("email", "ashok" + System.currentTimeMillis() + "@example.com");
		body.put("status", "active");

		Response response = given().header("Content-Type", "application/json")
				.header("Authorization", "Bearer f314c951bd87e39f6328a2b861ddf5233d9aab5504de7dbe992cb6baaafb4fdd")
				.pathParam("version", "v2").body(body).when().post("public/{version}/users");

		Assert.assertEquals(response.getStatusCode(), 201, "Expected HTTP status 201 Created");
		Assert.assertEquals(response.contentType(), "application/json; charset=utf-8");
		Assert.assertEquals(response.jsonPath().getString("name"), "ashok", "name is mismatched");
		Assert.assertEquals(response.jsonPath().getString("gender"), "male", "gender is mismatched");
		Assert.assertEquals(response.jsonPath().getString("email"), body.get("email"), "Email id is mismatched");
		Assert.assertEquals(response.jsonPath().getString("status"), "active", "gender is mismatched");
		response.prettyPrint();

	}

	// https://dummyjson.com/users/add
	/*
	 * /{ "firstName": "Ashok", "lastName": "Bade", "age": 30, "address": {
	 * "street": "123 Main St", "city": "Pune", "postalCode": "411001" } }
	 */

	@Test
	public void postReqwithJSONOjbect() {

		RestAssured.baseURI = "https://dummyjson.com/";

		JSONObject requestBody = new JSONObject();
		requestBody.put("firstName", "ashok");
		requestBody.put("lastName", "Bade");
		requestBody.put("age", "30");

		JSONObject address = new JSONObject();
		address.put("street", "123 Main St");
		address.put("city", "Pune");
		address.put("postalCode", "411001");

		requestBody.put("address", address);

		Response response = given().header("Content-Type", "application/json").body(requestBody.toString()).when()
				.post("users/add");
		Assert.assertEquals(response.getStatusCode(), 201, "Expected 201");
		Assert.assertEquals(response.jsonPath().getString("firstName"), "ashok", "name mismatched");
		Assert.assertEquals(response.jsonPath().getString("lastName"), "Bade", "lastname mismatched");
		Assert.assertEquals(response.jsonPath().getString("age"), "30", "age mismatched");
		Assert.assertEquals(response.jsonPath().getString("address.street"), "123 Main St", "invalid address");
		Assert.assertEquals(response.jsonPath().getString("address.city"), "Pune", "invalid city");
		Assert.assertEquals(response.jsonPath().getString("address.postalCode"), "411001", "invalid postal code");
		response.prettyPrint();

	}

	//

	@Test
	public void postReqwithExternalJSON() {
		RestAssured.baseURI = "https://dummyjson.com/";
		// File file=new File("src/test/resources/postReq.json");
//		 ClassLoader classLoader = getClass().getClassLoader();
//	        File file = new File(classLoader.getResource("postReq.json").getFile());
		ClassLoader classLoader = getClass().getClassLoader();
		URL resource = classLoader.getResource("postReq.json");
		File file = new File(resource.getFile());

		given().header("Content-Type", "application/json").body(file).when().post("users/add").prettyPrint();
	}

	// ****************serialization******************************************
	@Test
	public void postReqwithPOJO() {
		// for serialization add jackson(databind api),yasson etc dependency then rest
		// assured serialize
		RestAssured.baseURI = "https://dummyjson.com/";
		coreFeaturePOJO pojobody = new coreFeaturePOJO("ashok", "male", "asthsa@demo.com", "active");
		System.out.println("pojo body" + " " + pojobody);

		given().header("Content-Type", "application/json").body(pojobody).when().post("users/add").prettyPrint();
	}

	@Test
	public void postReqwithLombok() {
		RestAssured.baseURI = "https://dummyjson.com/";
		coreFeatureLOMBOK pojobody = new coreFeatureLOMBOK("ashok", "male", "asthsa@demo.com", "active");
		System.out.println("pojo body" + " " + pojobody);

		given().header("Content-Type", "application/json").body(pojobody).when().post("users/add").prettyPrint();

	}

	@Test
	public void postReqwithLombokBuilder() {
		RestAssured.baseURI = "https://dummyjson.com/";
		coreFeatureLOMBOK pojobody = coreFeatureLOMBOK.builder().firstName("seema").email("seema34@mail.com")
				.gender("female").status("active").build();

		Response resonse = given().header("Content-Type", "application/json").body(pojobody).when().post("users/add");
		String name = resonse.jsonPath().getString("firstName");
		System.out.println("name is " + name);
		Assert.assertEquals(name, pojobody.getFirstName());
		resonse.prettyPrint();

	}
	// *********************Deserialization****************************************

	@Test
	public void getAllProductforDesealization() {
		RestAssured.baseURI = "https://gorest.co.in/";
		Response response = given().log().all().header("Content-Type", "application/json").when()
				.get("public/v2/users/7440177");
		response.prettyPrint();
		ObjectMapper mapper = new ObjectMapper();
		String responsebdoy = response.getBody().asString();
		try {
			desearilization desearlization1 = mapper.readValue(responsebdoy, desearilization.class);
			System.out.println(desearlization1);
			Assert.assertEquals(desearlization1.getName(), "Gati Asan");
			Assert.assertEquals(desearlization1.getEmail(), "asan_gati@west-yundt.test");
			Assert.assertEquals(desearlization1.getGender(), "female");
		} catch (JsonProcessingException e) {

			e.printStackTrace();
		}

	}

	@Test
	public void getAllProductforDesealizationLombok() {
		RestAssured.baseURI = "https://gorest.co.in/";
		Response response = given().log().all().header("Content-Type", "application/json").when()
				.get("public/v2/users/7440177");
		response.prettyPrint();
		ObjectMapper mapper = new ObjectMapper();
		String responsebdoy = response.getBody().asString();
		try {
			desearlizationLombok desearlization1 = mapper.readValue(responsebdoy, desearlizationLombok.class);
			System.out.println(desearlization1);
			Assert.assertEquals(desearlization1.getName(), "Gati Asan");
			Assert.assertEquals(desearlization1.getEmail(), "asan_gati@west-yundt.test");
			Assert.assertEquals(desearlization1.getGender(), "female");
		} catch (JsonProcessingException e) {

			e.printStackTrace();
		}

	}

	@Test
	public void getAllUserWithDesearlization() {
		RestAssured.baseURI = "https://gorest.co.in/";
		Response response = given().when().get("public/v2/users");
		response.prettyPrint();
		ObjectMapper mapper = new ObjectMapper();
		try {
			desearlizationLombok[] desObj = mapper.readValue(response.getBody().asString(),
					desearlizationLombok[].class);
			for (desearlizationLombok data : desObj) {
				System.out.println("Id" + data.getId());
				System.out.println("name" + data.getName());
				System.out.println("email" + data.getEmail());
				System.out.println("gender" + data.getGender());
				System.out.println("status" + data.getStatus());
			}
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void getAllProductNestedJSON() {
		RestAssured.baseURI = "https://fakestoreapi.com/";

		Response response = given().when().get("products");
		response.prettyPrint();
		ObjectMapper mapper = new ObjectMapper();
		try {
			productsPOJO[] product = mapper.readValue(response.getBody().asString(), productsPOJO[].class);
			for (productsPOJO products : product) {
				System.out.println("id" + products.getId());
				System.out.println("id" + products.getTitle());
				System.out.println("id" + products.getCategory());
				System.out.println("id" + products.getDescription());
				System.out.println("id" + products.getImage());
				System.out.println("id" + products.getPrice());
				System.out.println("id" + products.getRating().getCount());
				System.out.println("id" + products.getRating().getRate());
			}
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void createPetReqComplexPOJO() {

		// serialization-pojo to json
		petStoreComplexPOJO.Category category = new petStoreComplexPOJO.Category(2, "trump");
		List<String> photoUrls = Arrays.asList("test@ex.com", "tester@fx.com");
		petStoreComplexPOJO.Tag tag1 = new petStoreComplexPOJO.Tag(2, "dogs");
		petStoreComplexPOJO.Tag tag2 = new petStoreComplexPOJO.Tag(3, "doggy");
		List<Tag> tags = Arrays.asList(tag1, tag2);
		petStoreComplexPOJO POJObody = new petStoreComplexPOJO(2, "carvinvas", "available", category, photoUrls, tags);

		RestAssured.baseURI = "https://petstore.swagger.io";

		Response response = given().header("Content-Type", "application/json").body(POJObody).when().post("/v2/pet");
		response.prettyPrint();

		// deserialization json-pojo

		ObjectMapper mapper = new ObjectMapper();

		try {
			petStoreComplexPOJO petRes = mapper.readValue(response.getBody().asString(), petStoreComplexPOJO.class);
			System.out.println(petRes.getName());
			System.out.println(petRes.getId());
			System.out.println(petRes.getStatus());
			System.out.println(petRes.getCategory().getId());
			System.out.println(petRes.getCategory().getName());
			System.out.println(petRes.getPhotoUrls());
			System.out.println(petRes.getTags().get(0).getName());
			System.out.println(petRes.getTags().get(0).getId());
			System.out.println(petRes.getTags().get(1).getName());
			System.out.println(petRes.getTags().get(1).getId());

		} catch (JsonProcessingException e) {

			e.printStackTrace();
		}

	}
	
	@Test
	public void createPetReqComplexUsingBuilderPOJO() {

		// serialization-pojo to json
		petStoreComplexPOJO.Category category= petStoreComplexPOJO.Category.builder().id(200).name("tommy").build();
		petStoreComplexPOJO.Tag tag1=new petStoreComplexPOJO.Tag().builder().id(300).name("Bunny").build();
		petStoreComplexPOJO.Tag tag2=new petStoreComplexPOJO.Tag().builder().id(400).name("tunny").build();
		
		List<Tag>tags=Arrays.asList(tag1,tag2);
		
		List<String> photoUrls = Arrays.asList("test@ex.com", "tester@fx.com");
		
		petStoreComplexPOJO POJObody =petStoreComplexPOJO.builder().id(30000).name("yummy").status("Unavailable").category(category).photoUrls(photoUrls).tags(tags).build();

		RestAssured.baseURI = "https://petstore.swagger.io";

		Response response = given().header("Content-Type", "application/json").body(POJObody).when().post("/v2/pet");
		response.prettyPrint();

		// deserialization json-pojo

		ObjectMapper mapper = new ObjectMapper();

		try {
			petStoreComplexPOJO petRes = mapper.readValue(response.getBody().asString(), petStoreComplexPOJO.class);
			System.out.println(petRes.getName());
			System.out.println(petRes.getId());
			System.out.println(petRes.getStatus());
			System.out.println(petRes.getCategory().getId());
			System.out.println(petRes.getCategory().getName());
			System.out.println(petRes.getPhotoUrls());
			System.out.println(petRes.getTags().get(0).getName());
			System.out.println(petRes.getTags().get(0).getId());
			System.out.println(petRes.getTags().get(1).getName());
			System.out.println(petRes.getTags().get(1).getId());

		} catch (JsonProcessingException e) {

			e.printStackTrace();
		}

	}
	
	//************XML validations************************************************
	
	@Test
	public void getAllUserAPIinXML()
	{
		RestAssured.baseURI="https://gorest.co.in/";
		
		Response response=given()
		.when()
		.get("public/v2/users.xml");
		
		String responebody=response.getBody().asString();
		
		XmlPath xmlpath=new XmlPath(responebody);
		System.out.println(xmlpath.getString("objects.@type"));
		
		//fetch all type for all element
		
		List<String> typeele=xmlpath.getList("objects.object.id.@type");
		
		for(String ele:typeele)
		{
		
			if(ele.equalsIgnoreCase("integer"))
			{
				System.out.println(ele +"pass");
			}
		}
		
		//Fetch all Id text values from the xml response
        List<Integer> typeeleid=xmlpath.getList("objects.object.id");
	
		System.out.println(typeeleid);
			
		
	}
	//**************SSL AUTH handle***************
	@Test
	public void sslTest()
	{
		Response response=given()
				.relaxedHTTPSValidation()
		.when()
		.get("https://untrusted-root.badssl.com/");
		int statuscode=response.getStatusCode();
		if(statuscode==200)
		{
			System.out.println("pass");
		}
	}
	
	@Test
	public void sslTestwithConfig()
	{
		
		RestAssured.config=RestAssuredConfig.config().sslConfig(SSLConfig.sslConfig().relaxedHTTPSValidation());
		Response response=given()
				
		.when()
		.get("https://untrusted-root.badssl.com/");
		int statuscode=response.getStatusCode();
		if(statuscode==200)
		{
			System.out.println("pass");
		}
	}
	
	//***********JSONQUERY*********************************************
	//small json-pojo
	//ObjectMapper-->get/set: assert
	//huge json-->pojo not good approach
	//jsonpath query: jayway jsonpath lib
	//conditional based query : result: assert
	//******xmlpath : xmlpath query
	
	@Test
	public void getAllProductwithJSONPath()
	{
	RestAssured.baseURI="https://fakestoreapi.com";
	Response response=given()
		.when()
		.get("/products");
	
	String responseBody=response.getBody().asString();
	ReadContext cts=JsonPath.parse(responseBody);
	List<Integer>ids=cts.read("$..id");
	System.out.println(ids.size());
	}
	@Test
	public void getAllProductwithPair()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		Response response=given()
		.when()
		.get("/products");
		String resBody=response.getBody().asString();
		ReadContext data=JsonPath.parse(resBody);
		List<Map<String, Object>> ids=data.read("$.[*].['id','title']");
		for(Map<String,Object> e: ids)
		{
		int id=	(Integer)e.get("id");
		String title=(String)e.get("title");
		System.out.println("id :" +id);
		System.out.println("title :"+title);
		System.out.println("--------------------------------------------------------");
		}
	}
	@Test
	public void getAllProduct3Attribute()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		Response response=given()
		.when()
		.get("/products");
		
		String resBody=response.getBody().asString();
		ReadContext ct=JsonPath.parse(resBody);
		List<Map<String,Object>> ele=ct.read("$.[*].['id','title','category']");
		for(Map<String,Object> e: ele) {
		int id	=(Integer)e.get("id");
		String title=(String)e.get("title");
		String category=(String)e.get("category");
		System.out.println("id :"+id);
		System.out.println("title :"+title);
		System.out.println("category :"+ category);
		System.out.println("----------------------------------------------------");
		
		}
		
	}
	
	@Test
	public void getAllProductNestedAttribute()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		Response response=given()
		.when()
		.get("/products");
		String resBody=response.getBody().asString();
		ReadContext ct=JsonPath.parse(resBody);
		List<Number>num=ct.read("$.[*].rating.rate");
		for(Number d: num) {
			System.out.println(d);
		}
	}
	//1. get the id which has category is electronics
	//$.[?(@.category=='electronics')].id
	//2.get the title which has category is electronics
	//$.[?(@.category=='electronics')].title
	//3.get the id and title which has category is electronics
	//$.[?(@.category=='electronics')].['id','title']
	//get the nested rating.rate which has category is electronics
	//$.[?(@.category=='electronics')].rating.rate
	//4. get the id which has category is electronics and price is greather than 10
	//$.[?(@.category=='electronics' && (@.price>10))].id
	//5. Contains->i want the id which has title containing sumsunh
	//$.[?(@.title =~ /.*Samsung .*/i)].id
	//6. i want the id which has title start with -samsung
	//$.[?(@.title =~ /^Samsung .*/i)].id
	//7.i want the id which has title end with 
	//$.[?(@.title =~ /.*Ultra-Thin$/i)].id
	
	//********XMLQUERY*****************
	//dependency- no need to add 
	
	@Test
	public void XmlTestPathTest()
	{
		RestAssured.baseURI="";
		Response response=given()
		.when()
		.get("");
		String resbody=response.body().asString();
		XmlPath xmlpath=new XmlPath(resbody);
		List<String> name=xmlpath.getList("MRData.CircuiTable.Circuit.CircuitName");
		for(String e : name)
		{
			System.out.println(e);
		}
	}
	
}
