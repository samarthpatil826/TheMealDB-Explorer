package com.jsp.mealdb.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.jsp.mealdb.client.MealDbClient;
import com.jsp.mealdb.dto.CategoryAllResponse;
import com.jsp.mealdb.dto.CategoryMealResponse;
import com.jsp.mealdb.dto.MealResponse;

@Service
public class MealServiceImpl implements MealService {
	
	private final MealDbClient md;
	
	public MealServiceImpl(MealDbClient md) {
		
		this.md=md;
	}

	@Override
	@Cacheable(cacheNames = "meals", key = "#name")
	public MealResponse searchByName(String name) {
		
		return md.searchByName(name);
	}

	@Override
	@Cacheable(cacheNames = "foodById", key = "#id")
	public MealResponse searchById(String id) {
		
		return md.getById(id);
	}

	@Override
	@Cacheable(cacheNames = "randomMeal")
	public MealResponse getRandomMeals() {
		// TODO Auto-generated method stub
		return md.getRandomMeal();
	}

	@Override
	@Cacheable(cacheNames = "categories")
	public CategoryAllResponse getAllCategories() {
		// TODO Auto-generated method stub
		return md.getCategories();
	}

	@Override
	@Cacheable(cacheNames = "foodByCategory", key = "#category")
	public CategoryMealResponse getMealByCategory(String category) {
		// TODO Auto-generated method stub
		return md.getByCategory(category);
	}

}
