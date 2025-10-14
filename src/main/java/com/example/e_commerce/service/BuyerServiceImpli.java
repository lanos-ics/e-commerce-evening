package com.example.e_commerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.e_commerce.model.Buyer;
import com.example.e_commerce.model.Category;
import com.example.e_commerce.repo.BuyerRepository;

@Service
public class BuyerServiceImpli implements BuyerServices{
	
	@Autowired
	

	@Override
	public List<Buyer> getBuyer() {
		// TODO Auto-generated method stub
		//List<Buyer> existingBuyer =BuyerRepository.findAll();
		//return existingBuyer;
		return null;
	
	}

	@Override
	public Buyer addBuyer(Buyer buyer) {
		// TODO Auto-generated method stub
		//BuyerRepository.Save
		return null;
	}

	@Override
	public Buyer updateBuyer(Long buyerId, Buyer buyer) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Buyer deleteBuyer(Long buyerID) {
		// TODO Auto-generated method stub
		return null;
	}

}
