package com.tap.model;

public class CartItem {

	private int id;
	private String name;
	private int quantity;
	private float price;
	private int restaurantId;
	private double TotalPrice;

	
	
	public CartItem(int id, String name, int quantity, float price,int restaurantId,double TotalPrice) {
		super();
		this.id = id;
		this.name = name;
		this.quantity = quantity;
		this.price = price;
		this.restaurantId=restaurantId;
		this.TotalPrice=TotalPrice;
	}


	public CartItem() {
		
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getQuantity() {
		return quantity;
	} 


	public void setQuantity(int quantity) {
		this.quantity = quantity;
		this.TotalPrice = this.price * quantity;  // Update Total Price when quantity is set
	}


	public float getPrice() {
		return price;
	}


	public void setPrice(float price) {
		this.price = price;
		this.TotalPrice = price * this.quantity;//update total price when price is set
		
	}


	public int getRestaurantId() {
		return restaurantId;
	}


	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}


	public double getTotalPrice() {
		return price*quantity;
	}


	@Override
	public String toString() {
		return "CartItem [id=" + id + ", name=" + name + ", quantity=" + quantity + ", price=" + price
				+ ", restaurantId=" + restaurantId + ", TotalPrice=" + TotalPrice + "]";
	}

	
	
	
	
	
}
