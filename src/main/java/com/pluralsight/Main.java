package com.pluralsight;
import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.println("We have the following items in stock: ");
        System.out.println(" ");
        //System.out.println(getInventory());

        ArrayList<Product> inventory = getInventory();

        for(Product p : inventory){ //use this when you need to display or do something with your inventory
            System.out.println("Product id:"+ p.getId() + " " + p.getProduct() + " for the price of " + p.getPrice());
            System.out.println();
        }


    }

        //methods to store the fruits
       public static  ArrayList<Product> getInventory(){
            ArrayList<Product> inventory = new ArrayList<Product>(); //inventory is the name  //inventory.add since name is inventory
            inventory.add(new Product(12345,"Banana", 2.91));
            inventory.add(new Product(45122,"Vase",3.99));
            inventory.add(new Product(78999,"Cereal", 5.99));
            inventory.add(new Product(55555,"Flowers", 14.99));
            inventory.add(new Product(11111,"Table", 44.99));




            return inventory;

        }


// create method to print out

    }

