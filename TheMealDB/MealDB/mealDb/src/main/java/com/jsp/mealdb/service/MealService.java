package com.jsp.mealdb.service;

import com.jsp.mealdb.dto.CategoryAllResponse;
import com.jsp.mealdb.dto.CategoryMealResponse;
import com.jsp.mealdb.dto.MealResponse;

public interface MealService {
	
	MealResponse searchByName(String name);
	
	MealResponse searchById(String id);
	
	MealResponse getRandomMeals();
	
	CategoryAllResponse getAllCategories();
	
	CategoryMealResponse getMealByCategory(String category);

}
