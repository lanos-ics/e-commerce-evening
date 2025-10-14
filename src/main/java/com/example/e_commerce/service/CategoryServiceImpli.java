package com.example.e_commerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.e_commerce.exception.ResourceNotFoundException;
import com.example.e_commerce.model.Category;
import com.example.e_commerce.repo.CategoryRepository;

@Service
public class CategoryServiceImpli implements CategoryService {

	@Autowired
	private CategoryRepository categoryRepository;
	
//	List<Category> categories = new ArrayList<>(); // in memory database
	
	@Override
	public List<Category> getCategories() {
		// TODO Auto-generated method stub
		List<Category> existingCategories = categoryRepository.findAll();
		return existingCategories;
	}
	

	@Override
	public Category addCategory(Category category) {
		// category ko direct category repository mai save karna hai. 
		
		categoryRepository.save(category);
		
		// save karne ke baad jo category save ho gai hai ussko return karna hai.
		Optional<Category> savedCategory = categoryRepository.findById(category.getCategoryId());
		
		if(savedCategory.isPresent())
		{
			Category c = savedCategory.get();
			return c;
		}
		else
		{
			throw new ResourceNotFoundException("Category not able to be added!");
		}
		
		
	}


	@Override
	public Category updateCategory(Long categoryId, Category category) {
		Optional<Category> categoryToBeUpdated = categoryRepository
													.findById(categoryId);
		if(categoryToBeUpdated.isPresent())
		{
			Category existingCategory = categoryToBeUpdated.get();
			existingCategory.setCategoryName(category.getCategoryName());
			categoryRepository.save(existingCategory);
			return existingCategory;
		}
		else
		{
			throw new ResourceNotFoundException("Category Not Found.");
		}
		
	}


	@Override
	public Category deleteCategory(Long categoryID) {
		Optional<Category> categoryToBeDeleted = categoryRepository
				.findById(categoryID);
		
		if(categoryToBeDeleted.isPresent())
		{
			Category existingCategory = categoryToBeDeleted.get();
			categoryRepository.deleteById(categoryID);
			return existingCategory;
		}
		else
		{
			throw new ResourceNotFoundException("Category not found");
		}
	}



	
}
