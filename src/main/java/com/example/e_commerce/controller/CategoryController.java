package com.example.e_commerce.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.e_commerce.model.Category;
import com.example.e_commerce.service.CategoryService;

@RestController
@RequestMapping("/api/v1")
public class CategoryController {

	// step 01 : (dependency of categoryService interface)
	private CategoryService categoryService;
	
	@GetMapping("/categories")
	public List<Category> getCategories()
	{
		List<Category> categories = categoryService.getCategories();
		return categories ;
	}
	
	@PostMapping("/categories")
	String addCategory(@RequestBody Category newCategory)
	{
		String message = categoryService.addCategory(newCategory);
		return message;
		
	}
	
}
