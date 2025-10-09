package com.pluralsight;
import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.Buffer;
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

        ArrayList<Product> inventory = getInventory(); //you create this to print the inventory

        for (Product p : inventory) { //use this when you need to display or do something with your inventory
            //you don't need i
            System.out.println("Product id:" + p.getId() + " " + p.getProduct() + " for the price of " + p.getPrice());
            System.out.println();
        }
        String mainMenu = """
                What do you want to do?
                 1- List all products
                 2- Lookup a product by its id
                 3- Find all products within a price range
                 4- Add a new product
                 5- Quit the application
                """;

        while (true) {
            System.out.println(mainMenu);
            int command = ConsoleHelper.promptForInt("Enter your command:");

        }
        //methods to store the fruits
    }     public static ArrayList<Product> getInventory () {
        ArrayList<Product> inventory = new ArrayList<Product>();
        //inventory is the name  //inventory.add since name is inventory

        inventory.add(new Product(12345, "Banana", 2.91));
        inventory.add(new Product(45122, "Vase", 3.99));
        inventory.add(new Product(78999, "Cereal", 5.99));
        inventory.add(new Product(55555, "Flowers", 14.99));
        inventory.add(new Product(11111, "Table", 44.99));

        return inventory;
    }
            public static ArrayList<Product> getInventoryFromFile () {
                ArrayList<Product> inventory = new ArrayList<Product>();
                try {
                    FileReader fileReader = new FileReader("inventory.csv");
                    BufferedReader br = new BufferedReader(fileReader);

                    String lineFromString;

                    while ((lineFromString = br.readLine()) != null) {
                        String[] parts = lineFromString.split("\\|");
                        int id = Integer.parseInt(parts[0]);
                        String name = parts[1];
                        double price = Double.parseDouble(parts[2]);

                        Product p = new Product(id, name, price);
                        inventory.add(p);
                    }

                } catch (Exception e) {
                    System.out.println("There was an error reading the file!");
                }

                return inventory;
            }


// create method

        }

