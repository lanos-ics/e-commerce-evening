package com.example.e_commerce.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.e_commerce.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
	 // custom ORM METHOD SIGNATURE;
	
}
