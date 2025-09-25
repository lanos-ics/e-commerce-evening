package com.example.e_commerce.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.e_commerce.model.Category;

@Service
public class CategoryServiceImplimentation implements CategoryService{

	List<Category> categories = new ArrayList<>();
	
	@Override
	public List<Category> getCategories() {
		// TODO Auto-generated method stub
		return categories;
	}

	@Override
	public String addCategory(Category newCategory) {
		// TODO Auto-generated method stub
		categories.add(newCategory);
		return "catgory added sucessfully!";
	}
	
	

}
