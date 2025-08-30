package com.qa.api.pojo;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class petStoreComplexPOJO {
	private Integer id;
	private String name;
	private String status;
	private Category category;
	private List<String>photoUrls;
	private List<Tag>tags;
	
	@Data
	@Builder
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Category{
		private Integer id;
		private String name;
		
	}
	@Data
	@Builder
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Tag{
		private Integer id;
		private String name;
	}
	

}
