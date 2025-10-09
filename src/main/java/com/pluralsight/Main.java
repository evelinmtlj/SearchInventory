package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    private static ArrayList<Product> inventory = getInventoryFromFile();//reads the new file

    public static void main(String[] args) {
        //you create this to print the inventory

        // Scanner scanner = new Scanner(System.in);
        // System.out.println("We have the following items in stock: ");
        //System.out.println(getInventory());
// sort alphabetically by name

        // for (Product p : inventory) { //use this when you need to display or do something with your inventory
        //you don't need i
        // System.out.println(p); //prints the new added items
        //System.out.println();
        // }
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
            int command = ConsoleHelper.promptForInt("Enter your command");

            switch (command) {
                case 1:
                    listAllProducts();
                    break;
                case 2:
                    searchById();
                    break;
                case 3:
                    findByPrice();
                    break;
                case 4:
                    addNewProduct();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid command!");
                    break;
            }


        }
        //methods to store the fruits
    }

    public static ArrayList<Product> getInventory() {
        ArrayList<Product> inventory = new ArrayList<Product>();
        //inventory is the name  //inventory.add since name is inventory

        inventory.add(new Product(12345, "Banana", 2.91));
        inventory.add(new Product(45122, "Vase", 3.99));
        inventory.add(new Product(78999, "Cereal", 5.99));
        inventory.add(new Product(55555, "Flowers", 14.99));
        inventory.add(new Product(11111, "Table", 44.99));

        return inventory;
    }

    public static ArrayList<Product> getInventoryFromFile() {
        ArrayList<Product> inventory = new ArrayList<Product>();
        try {
            FileReader fileReader = new FileReader("inventory.csv");
            BufferedReader br = new BufferedReader(fileReader);

            String lineFromFile;

            while ((lineFromFile = br.readLine()) != null) {
                String[] parts = lineFromFile.split("\\|");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double price = Double.parseDouble(parts[2]);
// create a new product
                Product p = new Product(id, name, price);
                // add the product
                inventory.add(p);
            }

            br.close(); //closes the file

        } catch (Exception e) {
            System.out.println("There was an error reading the file!");
        }

        return inventory;
    }

    public static void listAllProducts() {
        System.out.println("Current Inventory");
        System.out.println("------------------");
        for (Product p : inventory) {
            //System.out.println(p.getId()+ p.getProduct()+ p.getPrice());
            System.out.println(p);
        }
    }

    public static void searchById() { //methods

        try {
            int productId = ConsoleHelper.promptForInt("Enter ID");
            for (Product p : inventory) {
                if (p == null) {
                    continue;
                }
                if (productId == p.getId()) {
                    System.out.println(p);
                }
            }
        } catch (Exception e) {
            System.out.println("Invalid response");
        }

    }

    public static void findByPrice() {
        //ask the user for the min price
        try {
            float minPrice = ConsoleHelper.promptForFloat("Enter a min price");
            float maxPrice = ConsoleHelper.promptForFloat("Enter a max price");
            System.out.println("Products in price range: " + minPrice + " max price " + maxPrice);
            for (Product p : inventory) {
                if (p.getPrice() >= minPrice && p.getPrice() <= maxPrice) {
                    System.out.println(p);
                }
            }
        } catch (Exception e) {
            System.out.println("ERROR WRONG INPUT");
        }
    }

    public static void addNewProduct() {
        try {
            int id = ConsoleHelper.promptForInt("Enter a product ID");
            String product = ConsoleHelper.promptForString("Enter a product name");
            float price = ConsoleHelper.promptForFloat("Enter a price");
            //add the new product
            Product newProduct = new Product(id, product, price);
            inventory.add(newProduct);
            System.out.println("New product has been added " + newProduct);


        } catch (Exception e) {
            System.out.println("Product could not be added");
        }
    }

}








