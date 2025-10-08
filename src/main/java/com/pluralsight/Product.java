package com.pluralsight;

public class Product {
    private int id;
    private String Product;
    private double price;


    public double getPrice() {
        return price;
    }

    public String getProduct() {
        return Product;
    }

    public int getId() {
        return id;
    }




    public Product(int id, String product, double price) {
        this.id = id;
        Product = product;
        this.price = price;
    }





}
