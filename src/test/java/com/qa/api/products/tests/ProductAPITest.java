package com.qa.api.products.tests;

import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.productsPOJO;
import com.qa.api.utils.JsonPathUtils;
import com.qa.api.utils.JsonUtil;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class ProductAPITest extends BaseTest {

	@Test
	public void getProductTest() {
		Response response = restClient.get(BASE_URL_PRODUCTS, PRODUCT_ENDPOINT, null, null, AuthType.NO_AUTH,
				ContentType.JSON);
		productsPOJO product[] = JsonUtil.deserilize(response, productsPOJO[].class);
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
	}

	@Test
	public void getSingleUser() {
		Response response = restClient.get(BASE_URL_PRODUCTS, PRODUCT_ENDPOINT, null, null, AuthType.NO_AUTH,
				ContentType.JSON);
		Double minprice = JsonPathUtils.read(response, "min($[*].price)");
		System.out.println(minprice);
	}

	@Test
	public void readList() {
		Response response = restClient.get(BASE_URL_PRODUCTS, PRODUCT_ENDPOINT, null, null, AuthType.NO_AUTH,
				ContentType.JSON);
		List<Integer> ids = JsonPathUtils.readAsList(response, "$..id");
		System.out.println(ids);
	}

	@Test
	public void readMap() {
		Response response = restClient.get(BASE_URL_PRODUCTS, PRODUCT_ENDPOINT, null, null, AuthType.NO_AUTH,
				ContentType.JSON);
		List<Map<String, Object>> ids = JsonPathUtils.readAsMap(response, "$.[*].['id','title']");
		for (Map<String, Object> e : ids) {
			int id = (Integer) e.get("id");
			String title = (String) e.get("title");
			System.out.println("id :" + id);
			System.out.println("title :" + title);
			System.out.println("--------------------------------------------------------");
		}
	}
}
