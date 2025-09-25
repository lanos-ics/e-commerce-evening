package com.example.e_commerce.service;

import java.util.List;

import com.example.e_commerce.model.Category;

public interface CategoryService {
	
	public List<Category> getCategories();
	
	public String addCategory(Category newCategory);
}
