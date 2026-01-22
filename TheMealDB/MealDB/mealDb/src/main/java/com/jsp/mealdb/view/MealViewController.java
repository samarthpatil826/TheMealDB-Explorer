package com.jsp.mealdb.view;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.jsp.mealdb.dto.CategoryAll;
import com.jsp.mealdb.dto.CategoryAllResponse;
import com.jsp.mealdb.dto.CategoryMeal;
import com.jsp.mealdb.dto.CategoryMealResponse;
import com.jsp.mealdb.dto.MealDto;
import com.jsp.mealdb.dto.MealResponse;
import com.jsp.mealdb.service.MealService;

@Controller
public class MealViewController {
	
	private final MealService ms;
	
	
	public MealViewController(MealService ms) {
		
		this.ms=ms;
	}
	
	@GetMapping("/home")
	public String mainPage() {
		
		return "index";
	}
	
	@GetMapping("/search")
	public String searchFood(@RequestParam("name") String meal, Model m) {
		
		MealResponse response = ms.searchByName(meal);
		
		if (response == null || response.getMeals() == null) {
            m.addAttribute("message", "No meals found");
            return "error";
        }
		
		
//		MealDto res = response.getMeals().get(0);
		m.addAttribute("meals", response.getMeals());
		
		return "searchFood";
	}
	
	@GetMapping("/random")
	public String randomFood(Model m) {
		
		MealResponse response = ms.getRandomMeals();
		
		if (response == null || response.getMeals() == null || response.getMeals().isEmpty()) {
            m.addAttribute("error", "No meal found");
            return "error";
        }
		
		
		MealDto meal = response.getMeals().get(0);
		m.addAttribute("meal", meal);
		
		return "random";
	}
	
	@GetMapping("/meal/{id}")
	public String mealById(@PathVariable String id, Model m) {
		
		MealResponse response = ms.searchById(id);
		
		if (response == null || response.getMeals() == null || response.getMeals().isEmpty()) {
            m.addAttribute("error", "No meal found");
            return "error";
        }
		
		MealDto meal = response.getMeals().get(0);
		m.addAttribute("meal", meal);
		
		return "mealInfo";	
	}
	
	@GetMapping("/all")
	public String allCategories(Model m) {
		
		CategoryAllResponse response = ms.getAllCategories();
		
		if (response == null || response.getCategories() == null) {
            m.addAttribute("error", "No meal found");
            return "error";
        }
		
		List<CategoryAll> cate = response.getCategories();
		m.addAttribute("categories", cate);
		
		return "categories";
	}
	
	@GetMapping("/category/{category}")
	public String mealByCategory(@PathVariable String category, Model m) {
		
		CategoryMealResponse response = ms.getMealByCategory(category);
		
		if (response == null || response.getMeals() == null || response.getMeals().isEmpty()) {
            m.addAttribute("error", "No meal found");
            return "error";
        }
		
		List<CategoryMeal> meal = response.getMeals();
		
		m.addAttribute("category", category);
		m.addAttribute("meal", meal);
		
		return "categoryMeals";
	}
	

}
