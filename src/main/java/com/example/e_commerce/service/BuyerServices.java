package com.example.e_commerce.service;

import java.util.List;

import com.example.e_commerce.model.Buyer;

public interface BuyerServices {
public List<Buyer> getBuyer();
	
	public Buyer addBuyer(Buyer buyer);
	 
	public Buyer updateBuyer(Long buyerId, Buyer buyer);
	public Buyer deleteBuyer(Long buyerID);
	 

}
