package com.example.e_commerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Seller {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long sellerId;
	private String sellerName;
	private String sellerNumber;
	private String sellerProducts;
	public Long getSellerId() {
		return sellerId;
	}
	public void setSellerId(Long sellerId) {
		this.sellerId = sellerId;
	}
	public String getSellerName() {
		return sellerName;
	}
	public void setSellerName(String sellerName) {
		this.sellerName = sellerName;
	}
	public String getSellerNumber() {
		return sellerNumber;
	}
	public void setSellerNumber(String sellerNumber) {
		this.sellerNumber = sellerNumber;
	}
	public String getSellerProducts() {
		return sellerProducts;
	}
	public void setSellerProducts(String sellerProducts) {
		this.sellerProducts = sellerProducts;
	}
	@Override
	public String toString() {
		return "Seller [sellerId=" + sellerId + ", sellerName=" + sellerName + ", sellerNumber=" + sellerNumber
				+ ", sellerProducts=" + sellerProducts + "]";
	}
	
}
