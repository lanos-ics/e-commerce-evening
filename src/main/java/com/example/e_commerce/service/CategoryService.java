package com.example.e_commerce.service;

import java.util.List;

import com.example.e_commerce.model.Category;

public interface CategoryService {
	
	
	public List<Category> getCategories();
	
	public Category addCategory(Category category);
	 
	public Category updateCategory(Long categoryId, Category category);
	public Category deleteCategory(Long categoryID);
	
	

}
