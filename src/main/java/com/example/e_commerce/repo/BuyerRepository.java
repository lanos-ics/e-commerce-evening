package com.example.e_commerce.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.e_commerce.model.Buyer;

public interface BuyerRepository extends JpaRepository<Buyer, Long>{

}
