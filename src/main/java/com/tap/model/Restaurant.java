package com.tap.model;

import java.math.BigDecimal;

public class Restaurant {

    private int restaurantId;
    private String restaurantName;
    private String imageUrl;
    private BigDecimal rating;
    private String deliveryTime;
    private String cuisineType;
    private String address;
    private String description;
    private boolean isActive;


    // Default constructor
    public Restaurant() {

    }


    // Constructor for GET operations
    public Restaurant(int restaurantId,
                      String restaurantName,
                      String imageUrl,
                      BigDecimal rating,
                      String deliveryTime,
                      String cuisineType,
                      String address,
                      String description,
                      boolean isActive) {

        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.imageUrl = imageUrl;
        this.rating = rating;
        this.deliveryTime = deliveryTime;
        this.cuisineType = cuisineType;
        this.address = address;
        this.description = description;
        this.isActive = isActive;
    }


    // Constructor for INSERT operations
    public Restaurant(String restaurantName,
                      String imageUrl,
                      BigDecimal rating,
                      String deliveryTime,
                      String cuisineType,
                      String address,
                      String description,
                      boolean isActive) {

        this.restaurantName = restaurantName;
        this.imageUrl = imageUrl;
        this.rating = rating;
        this.deliveryTime = deliveryTime;
        this.cuisineType = cuisineType;
        this.address = address;
        this.description = description;
        this.isActive = isActive;
    }


    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }


    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }


    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }


    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }


    public String getDeliveryTime() {
        return deliveryTime;
    }

    public void setDeliveryTime(String deliveryTime) {
        this.deliveryTime = deliveryTime;
    }


    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }


    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }


    @Override
    public String toString() {

        return "Restaurant{" +
                "restaurantId=" + restaurantId +
                ", restaurantName='" + restaurantName + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", rating=" + rating +
                ", deliveryTime='" + deliveryTime + '\'' +
                ", cuisineType='" + cuisineType + '\'' +
                ", address='" + address + '\'' +
                ", description='" + description + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}