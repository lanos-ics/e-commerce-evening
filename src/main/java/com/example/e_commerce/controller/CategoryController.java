package com.example.e_commerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.e_commerce.model.Category;
import com.example.e_commerce.service.CategoryService;
import com.sun.net.httpserver.HttpsServer;

@RestController
@RequestMapping("/api/v1")
public class CategoryController {

	// step 01 : (dependency of categoryService interface)
	@Autowired
	private CategoryService categoryService;
	
	@GetMapping("/categories")
	public ResponseEntity<List<Category>> getCategories()
	{
		List<Category> categories = categoryService.getCategories();
		return ResponseEntity.ok().body(categories);
	}
	
	@PostMapping("/categories")
	ResponseEntity<String> addCategory(@RequestBody Category newCategory)
	{
		String message = categoryService.addCategory(newCategory);
		return ResponseEntity.accepted().body(message);
		
	}
	
	
}
