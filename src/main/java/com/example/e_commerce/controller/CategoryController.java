package com.example.e_commerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.e_commerce.model.Category;
import com.example.e_commerce.service.CategoryService;

@RestController
@RequestMapping("/api/v1")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;
	
	@GetMapping("/categories")
	public ResponseEntity<List<Category>> getCategories(
				
			)
	{
		List<Category> existingCategories = categoryService.getCategories();
		return ResponseEntity.ok().body(existingCategories);
	}
	
	@PostMapping("/categories")
	public ResponseEntity<Category> addCategory(@RequestBody Category category)
	{
		Category addedCategory = categoryService.addCategory(category);
		return ResponseEntity.accepted().body(addedCategory);
	}
	
	@PutMapping("/admin/category/{categoryId}")
	public ResponseEntity<Category> updateCategory(@PathVariable Long categoryId, @RequestBody Category category)
	{
		Category updatedCategory = categoryService.updateCategory(categoryId, category);
		return ResponseEntity.accepted().body(updatedCategory);
	}
	
	@DeleteMapping("/admin/category/{categoryId}")
	public ResponseEntity<Category> DeleteCategory(@PathVariable Long categoryId)
	{
		Category category = categoryService.deleteCategory(categoryId);
		return ResponseEntity.ok().body(category);
	}
	
	
}
