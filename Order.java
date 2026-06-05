package com.example.coffeshopgroup3;

public class Order {
    private String coffeeType;
    private int quantity;
    private String toppings;

    // MUST HAVE EMPTY CONSTRUCTOR FOR FIREBASE
    public Order() {}

    public Order(String coffeeType, int quantity, String toppings) {
        this.coffeeType = coffeeType;
        this.quantity = quantity;
        this.toppings = toppings;
    }

    // GETTERS — MUST HAVE ALL GETTERS
    public String getCoffeeType() {
        return coffeeType;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getToppings() {
        return toppings;
    }
}