package com.pluralsight;

public class Product {
    private int id;
    private String product;
    private double price;


    public double getPrice() {
        return price;
    }

    public String getProduct() {
        return product;
    }

    public int getId() {
        return id;
    }




    public Product(int id, String product, double price) {
        this.id = id;
        this.product = product;
        this.price = price;
    }

    public String toString(){
        //return id + " | " + Product + " | $" + price;
        return String.format("#%-8d %-18s $%-10.2f", id, product, price );
    }





}
