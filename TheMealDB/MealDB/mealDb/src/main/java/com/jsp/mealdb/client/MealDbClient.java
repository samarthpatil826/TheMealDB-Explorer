package com.jsp.mealdb.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.jsp.mealdb.dto.CategoryAllResponse;
import com.jsp.mealdb.dto.CategoryMealResponse;
import com.jsp.mealdb.dto.MealResponse;


@Component
public class MealDbClient {
	
	
	 private final RestTemplate rTemp;
	 
	 private final String baseUrl;

	    public MealDbClient(RestTemplate restTemplate, @Value("${themealdb.base-url}") String baseUrl) {
	        this.rTemp = restTemplate;
	        this.baseUrl = baseUrl;
	    }
	
	 
	public MealResponse searchByName(String name) {
		
		return rTemp.getForObject(baseUrl + "/search.php?s={meal}", MealResponse.class,name);
	}
	
	public MealResponse getById(String id) {
		
		return rTemp.getForObject(baseUrl + "/lookup.php?i={id}", MealResponse.class,id);
	}
	
	public MealResponse getRandomMeal() {
		
		return rTemp.getForObject(baseUrl + "/random.php", MealResponse.class);
	}
	
	public CategoryMealResponse getByCategory(String cate) {
		
		return rTemp.getForObject(baseUrl + "/filter.php?c={cate}", CategoryMealResponse.class, cate);
	}
	
	public CategoryAllResponse getCategories() {
		
		return rTemp.getForObject(baseUrl + "/categories.php", CategoryAllResponse.class);
	}
}
