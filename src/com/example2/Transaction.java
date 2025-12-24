package com.example2;

public class Transaction {
	
	private String date;
	
	private Double price;

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Transaction(String date, Double price) {
		super();
		this.date = date;
		this.price = price;
	}

	@Override
	public String toString() {
		return "Transaction [date=" + date + ", price=" + price + "]";
	}
	
	
	

}
