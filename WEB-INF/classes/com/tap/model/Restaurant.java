package com.tap.model;

public class Restaurant {

	private int restaurantId;
	private String name;
	private String address;
	private String phoneNumber;
	private String cuisineType;
	private String deliveryTime;
	private int admineUserId;
	private int rating;
	private String isActive;
	private String imagePath;
	
	public Restaurant() {
		
	}

	public Restaurant(String name, String address, String phoneNumber, String cuisineType, String deliveryTime,
			int admineUserId, int rating, String isActive) {
		super();
		this.name = name;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.cuisineType = cuisineType;
		this.deliveryTime = deliveryTime;
		this.admineUserId = admineUserId;
		this.rating = rating;
		this.isActive = isActive;
	}
	
	

	public Restaurant(int restaurantId, String name, String address, String phoneNumber, String cuisineType,
			String deliveryTime, int admineUserId, int rating, String isActive, String imagePath) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.cuisineType = cuisineType;
		this.deliveryTime = deliveryTime;
		this.admineUserId = admineUserId;
		this.rating = rating;
		this.isActive = isActive;
		this.imagePath = imagePath;
	}

	public Restaurant(int restaurantId, String name, String address, String phoneNumber, String cuisineType,
			String deliveryTime, int admineUserId, int rating, String isActive) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.cuisineType = cuisineType;
		this.deliveryTime = deliveryTime;
		this.admineUserId = admineUserId;
		this.rating = rating;
		this.isActive = isActive;
	}

	public int getRestaurentId() {
		return restaurantId;
	}

	public void setRestaurentId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getCuisineType() {
		return cuisineType;
	}

	public void setCuisineType(String cuisineType) {
		this.cuisineType = cuisineType;
	}

	public String getDeliveryTime() {
		return deliveryTime;
	}

	public void setDeliveryTime(String deliveryTime) {
		this.deliveryTime = deliveryTime;
	}

	public int getAdminUserId() {
		return admineUserId;
	}

	public void setAdminUserId(int admineUserId) {
		this.admineUserId = admineUserId;
	}

	public int getRating() {
		return rating;
	}

	public void setRating(int rating) {
		this.rating = rating;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public String getImagePath() {
		return imagePath;
	}

	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}

	@Override
	public String toString() {
		return "Restaurent [restaurentId=" + restaurantId + ", name=" + name + ", address=" + address + ", phoneNumber="
				+ phoneNumber + ", cuisineType=" + cuisineType + ", deliveryTime=" + deliveryTime + ", adminUserId="
				+ admineUserId + ", rating=" + rating + ", isActive=" + isActive + ", imagePath=" + imagePath + "]";
	}

}
