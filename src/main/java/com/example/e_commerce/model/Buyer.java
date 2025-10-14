package com.example.e_commerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Buyer {
	@Id
	@GeneratedValue (strategy=GenerationType.IDENTITY)
	private Long buyerId;
	private String buyerName;
	private int buyerAge;
	private String buyerEmail;
	public Long getBuyerId() {
		return buyerId;
	}
	public void setBuyerId(Long buyerId) {
		this.buyerId = buyerId;
	}
	public String getBuyerName() {
		return buyerName;
	}
	public void setBuyerName(String buyerName) {
		this.buyerName = buyerName;
	}
	public int getBuyerAge() {
		return buyerAge;
	}
	public void setBuyerAge(int buyerAge) {
		this.buyerAge = buyerAge;
	}
	public String getBuyerEmail() {
		return buyerEmail;
	}
	public void setBuyerEmail(String buyerEmail) {
		this.buyerEmail = buyerEmail;
	}
	@Override
	public String toString() {
		return "Buyer [buyerId=" + buyerId + ", buyerName=" + buyerName + ", buyerAge=" + buyerAge + ", buyerEmail="
				+ buyerEmail + "]";
	}
	

}
