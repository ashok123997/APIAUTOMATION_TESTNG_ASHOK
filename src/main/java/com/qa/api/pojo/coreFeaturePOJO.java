package com.qa.api.pojo;

public class coreFeaturePOJO {
	
	//POJO- plan old java object-->any other format(json/xml/other)->serialization(marshelling)
	//any other format to pojo->deserialization(unmarshelling)
	//post: request body->json
	//POJO-->json->serialization
	//---response->json-->pojo->deserialization
	//GET:no body->no serialization
	//Response-->json->pojo->need deserialization
	//PUT-->both needed
	//PATCH-->both needed
	//DELETE->both not needed
	
	//1. serialization
	//create pojo class--eg. coreFeaturePOJO.java
	//fields/variables should be private
	//methods: getter/setter should be public(encapsulation)
	//constructor: default/parameterized
	//can not have any parent class/interface
	//can not have any business logic
	//only data carrier
	//no annotations
	//parent class of java-Object
	//
	private String name;
	private String gender;
	private String email;
	private String status;
	
//	public coreFeaturePOJO()
//	{
//		
//	}

	public coreFeaturePOJO(String name, String gender,String email,String status)
	{
		this.name=name;
		this.gender=gender;
		this.email=email;
		this.status=status;
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "coreFeaturePOJO [name=" + name + ", gender=" + gender + ", email=" + email + ", status=" + status + "]";
	}

	
	
	
}
