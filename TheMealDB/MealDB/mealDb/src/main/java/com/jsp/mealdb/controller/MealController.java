package com.jsp.mealdb.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.mealdb.dto.CategoryAllResponse;
import com.jsp.mealdb.dto.CategoryMealResponse;
import com.jsp.mealdb.dto.MealResponse;
import com.jsp.mealdb.service.MealService;

@RestController
@RequestMapping("/api/meals")
public class MealController {
	
	private final MealService ms;
	
	public MealController(MealService ms) {
		
		this.ms=ms;
	}
	
	@GetMapping("/search")
	public MealResponse searchMealByName(@RequestParam String name) {
		
		return ms.searchByName(name);
	}
	
	@GetMapping("/id/{id}")
	public MealResponse searchById(@PathVariable String id) {
		
		return ms.searchById(id);
	}
	
	@GetMapping("/random")
	public MealResponse getRandomFood() {
		
		return ms.getRandomMeals();
	}
	
	@GetMapping("/allcategories")
	public CategoryAllResponse getAllFoodCategories() {
		
		return ms.getAllCategories();
	}
	
	@GetMapping("/category/{category}")
	public CategoryMealResponse getFoodBYCategory(@PathVariable String category) {
		
		return ms.getMealByCategory(category);
	}

}
