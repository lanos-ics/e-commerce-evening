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

import com.example.e_commerce.model.Buyer;
import com.example.e_commerce.service.BuyerServices;

@RestController
@RequestMapping("/api")


public class BuyerController {
	
	@Autowired
	private BuyerServices  buyerService;
	
	@GetMapping("/buyer")
	public ResponseEntity<List<Buyer>> getBuyers()
	{
		
		List<Buyer> existingBuyers= buyerService.getBuyer();
		return ResponseEntity.ok().body(existingBuyers);
	}
	
	@PostMapping("/buyer")
	public ResponseEntity<Buyer>addBuyers(@RequestBody Buyer buyer)
	{
		Buyer addBuyers =buyerService.addBuyer(buyer);
		return ResponseEntity.accepted().body(addBuyers);
	}
	
	@DeleteMapping("/buyer/{id}")
	public ResponseEntity<Buyer> deleteBuyers(@PathVariable Long id)
	{
		Buyer deleteBuyers =buyerService.deleteBuyer(id);
		return ResponseEntity.ok().body(deleteBuyers);
	}
	
	@PutMapping("/buyer/{id}")
	public ResponseEntity<Buyer> updateBuyers(@PathVariable Long id, @RequestBody Buyer buyer )
	{
		Buyer updateBuyers = buyerService.updateBuyer(id, buyer);
		return ResponseEntity.ok().body(updateBuyers);
		
	}

}
