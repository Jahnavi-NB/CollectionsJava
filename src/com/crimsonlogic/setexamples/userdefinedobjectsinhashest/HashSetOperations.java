package com.crimsonlogic.setexamples.userdefinedobjectsinhashest;

import com.crimsonlogic.listexamples.userdefinedobjectscollectins.ElementsNotFoundException;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class HashSetOperations {

    HashSet<Product> productsSet = new HashSet<>();


    public void helperFunction() {
        int choice;
        do {
            System.out.println("\n1. Add Products");
            System.out.println("2. Display Products Using Iterator");
            System.out.println("3. Filter Products");
            System.out.println("4. Remove Product Using Iterator");
            System.out.println("5. Display Products Starting With R");
            System.out.println("6. Exit");

            System.out.println("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addProducts();
                    break;

                case 2:
                    displayProductsUsingIterator();
                    break;

                case 3:
                    System.out.println("Enter product name: ");
                    String productName = sc.next();

                    System.out.println("Enter product id: ");
                    int productId = sc.nextInt();

                    System.out.println("Enter maximum price: ");
                    float maxPrice = sc.nextFloat();

                    filterProducts(productName, productId, maxPrice);
                    break;

                case 4:
                    removeProductUsingIterator();
                    break;

                case 5:
                    filterProductsStartsWithR();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);
    }
    Scanner sc = new Scanner(System.in);

    public void addProducts() {

        System.out.println("Enter the number of products: ");
        int noOfProducts = sc.nextInt();

        System.out.println("Enter the product details:");

        for (int i = 0; i < noOfProducts; i++) {

            System.out.println("Enter product name: ");
            String productName = sc.next();

            System.out.println("Enter product id: ");
            int productId = sc.nextInt();

            System.out.println("Enter product price: ");
            Float productPrice = sc.nextFloat();

            Product products = new Product(productId, productName, productPrice);
            productsSet.add(products);
        }

        System.out.println("Products in HashSet:");
        for (Product p : productsSet) {
            System.out.println(p);
        }
    }


    public void displayProductsUsingIterator() {

        System.out.println("Product Details:");

        Iterator<Product> productIterator = productsSet.iterator();

        while (productIterator.hasNext()) {

            Product product = productIterator.next();

            System.out.println("Product ID: " + product.getProductId());
            System.out.println("Product Name: " + product.getProductName());
            System.out.println("Product Price: " + product.getProductPrice());
            System.out.println("-------------------------");
        }
    }


    public void filterProducts(String productName, int productId, float maxPrice) {

        Iterator<Product> productIterator = productsSet.iterator();

        while (productIterator.hasNext()) {

            Product product = productIterator.next();

            if (!(product.getProductName().equalsIgnoreCase(productName)
                    && product.getProductId() == productId
                    && product.getProductPrice() <= maxPrice)) {

                productIterator.remove();
            }
        }

        System.out.println("Filtered Products:");
        for (Product product : productsSet) {
            System.out.println(product);
        }
    }


    public void removeProductUsingIterator() {

        System.out.println("Enter Product ID to remove: ");
        int productIdToSearch = sc.nextInt();

        Iterator<Product> productIterator = productsSet.iterator();

        boolean flag = false;

        try {

            while (productIterator.hasNext()) {

                Product product = productIterator.next();

                if (productIdToSearch == product.getProductId()) {

                    productIterator.remove();
                    flag = true;
                    break;
                }
            }

            if (!flag) {
                throw new ElementsNotFoundException(
                        "Product ID " + productIdToSearch + " not found in the HashSet");
            }

        } catch (ElementsNotFoundException e) {

            System.out.println(e.getMessage());
        }

        System.out.println("HashSet After Removing Product: " + productsSet);
    }


    public void filterProductsStartsWithR() {

        System.out.println("Products starting with R:");

        for (Product product : productsSet) {

            if (product.getProductName().startsWith("R")) {

                System.out.println(product);
            }
        }
    }
}