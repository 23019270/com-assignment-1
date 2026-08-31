/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.phethani;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Products.java
 * Contains all the working methods for the Extreme IT Products application,
 * as required by the assignment brief:
 *   SearchProduct(), SaveProduct(), UpdateProduct(), DeleteProduct(),
 *   DisplayMenu(), CaptureProduct(), ExitApplication()
 */
public class Products {

    private ArrayList<Product> productList;
    private Scanner scanner;
    private boolean running;

    public Products() {
        productList = new ArrayList<Product>();
        scanner = new Scanner(System.in);
        running = true;
    }

    /**
     * Runs the whole application: the opening banner, then the menu loop.
     */
    public void run() {
        System.out.println("BRIGHT FUTURE TECHNOLOGIES APPLICATION");
        System.out.println("*****************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String startChoice = scanner.nextLine();

        if (!startChoice.trim().equals("1")) {
            ExitApplication();
            return;
        }

        while (running) {
            int choice = DisplayMenu();

            switch (choice) {
                case 1:
                    CaptureProduct();
                    break;
                case 2:
                    SearchProduct();
                    break;
                case 3:
                    UpdateProduct();
                    break;
                case 4:
                    DeleteProduct();
                    break;
                case 5:
                    PrintReport();
                    break;
                case 6:
                    ExitApplication();
                    break;
                default:
                    System.out.println("Invalid selection. Please choose an option between 1 and 6.");
            }

            if (running) {
                System.out.print("Enter (1) to launch menu or any other key to exit: ");
                String continueChoice = scanner.nextLine();
                if (!continueChoice.trim().equals("1")) {
                    ExitApplication();
                }
            }
        }
    }

    /**
     * Displays the main menu and returns the user's validated menu choice (1-6).
     */
    public int DisplayMenu() {
        System.out.println();
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print report.");
        System.out.println("(6) Exit Application.");
        System.out.println();

        int choice = -1;
        boolean valid = false;
        while (!valid) {
            System.out.print("Enter your choice >> ");
            String input = scanner.nextLine().trim();
            try {
                choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= 6) {
                    valid = true;
                } else {
                    System.out.println("Invalid selection. Please choose an option between 1 and 6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid selection. Please choose an option between 1 and 6.");
            }
        }
        return choice;
    }

    /**
     * Prompts the user for all details of a new product and saves it.
     */
    public void CaptureProduct() {
        System.out.println();
        System.out.println("CAPTURE A NEW PRODUCT");
        System.out.println("***********************");

        System.out.print("Enter the product code: ");
        String code = scanner.nextLine().trim();

        System.out.print("Enter the product name: ");
        String name = scanner.nextLine().trim();

        System.out.println("Select the product category:");
        System.out.println("Desktop Computer = 1");
        System.out.println("Laptop = 2");
        System.out.println("Tablet = 3");
        System.out.println("Printer = 4");
        System.out.println("Gaming Console = 5");
        System.out.println();

        String category = null;
        while (category == null) {
            System.out.print("Product Category >> ");
            String catInput = scanner.nextLine().trim();
            try {
                int catChoice = Integer.parseInt(catInput);
                category = getCategoryName(catChoice);
                if (category == null) {
                    System.out.println("Invalid product category. Please re-enter a valid product category.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid product category. Please re-enter a valid product category.");
            }
        }

        System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years: ");
        String warrantyInput = scanner.nextLine().trim();
        String warranty = warrantyInput.equals("1") ? "6 months" : "2 years";

        double price = readPrice("Enter the price for " + name + " >> ");
        int stockLevel = readStockLevel("Enter the stock level for " + name + " >> ");

        System.out.print("Enter the supplier for " + name + " >> ");
        String supplier = scanner.nextLine().trim();

        Product product = new Product(code, name, category, warranty, price, stockLevel, supplier);
        SaveProduct(product);

        System.out.println("Product details has been saved successfully!!!");
    }

    /**
     * Adds a captured product to the in-memory product list.
     */
    public void SaveProduct(Product product) {
        productList.add(product);
    }

    /**
     * Searches for a product by code and displays its details, or an error
     * message if the product cannot be found.
     */
    public void SearchProduct() {
        System.out.println();
        System.out.print("Please enter the product code to search: ");
        String code = scanner.nextLine().trim();

        Product found = findProductByCode(code);

        System.out.println();
        if (found != null) {
            System.out.println("PRODUCT SEARCH RESULTS");
            System.out.println("*****************************************");
            printProductDetails(found);
        } else {
            System.out.println("The product cannot be located. Invalid product code.");
        }
    }

    /**
     * Deletes a product after the user confirms the deletion.
     */
    public void DeleteProduct() {
        System.out.println();
        System.out.print("Please enter the product code to delete: ");
        String code = scanner.nextLine().trim();

        Product found = findProductByCode(code);

        if (found == null) {
            System.out.println("The product cannot be located. Invalid product code.");
            return;
        }

        System.out.print("Are you sure you want to delete " + found.getName() + "? (y) Yes, (n) No: ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("y")) {
            productList.remove(found);
            System.out.println("Product details has been deleted successfully!!!");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    /**
     * Updates the warranty, price and/or stock level of an existing product.
     */
    public void UpdateProduct() {
        System.out.println();
        System.out.print("Please enter the product code to update: ");
        String code = scanner.nextLine().trim();

        Product found = findProductByCode(code);

        if (found == null) {
            System.out.println("The product cannot be located. Invalid product code.");
            return;
        }

        System.out.print("Update the warranty? (y) Yes, (n) No: ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years: ");
            String warrantyInput = scanner.nextLine().trim();
            found.setWarranty(warrantyInput.equals("1") ? "6 months" : "2 years");
        }

        System.out.print("Update the product price? (y) Yes, (n) No: ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            double newPrice = readPrice("Enter the new price for " + found.getName() + " >> ");
            found.setPrice(newPrice);
        }

        System.out.print("Update the stock level? (y) Yes, (n) No: ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            int newStock = readStockLevel("Enter the new stock level for " + found.getName() + " >> ");
            found.setStockLevel(newStock);
        }

        System.out.println("Product details has been updated successfully!!!");
    }

    /**
     * Prints a full report of all saved products, using the ReportData class,
     * followed by summary totals.
     */
    public void PrintReport() {
        System.out.println();
        System.out.println("PRODUCT REPORT");
        System.out.println("*****************************************");

        if (productList.isEmpty()) {
            System.out.println("No products have been captured yet.");
            return;
        }

        double totalValue = 0;
        int index = 1;

        for (Product product : productList) {
            ReportData report = buildReportData(product);

            System.out.println();
            System.out.println("PRODUCT " + index);
            System.out.println("-----------------------------------------");
            System.out.println("PRODUCT CODE      >> " + report.getProductCode());
            System.out.println("PRODUCT NAME      >> " + report.getProductName());
            System.out.println("PRODUCT CATEGORY  >> " + report.getProductCategory());
            System.out.println("PRODUCT WARRANTY  >> " + report.getProductWarranty());
            System.out.println("PRODUCT PRICE     >> " + report.getProductPrice());
            System.out.println("PRODUCT STOCK LVL >> " + report.getProductStockLevel());
            System.out.println("PRODUCT SUPPLIER  >> " + report.getProductSupplier());

            totalValue += report.getProductPrice();
            index++;
        }

        double averagePrice = totalValue / productList.size();

        System.out.println();
        System.out.println("*****************************************");
        System.out.println("TOTAL PRODUCT COUNT: " + productList.size());
        System.out.println("TOTAL PRODUCT VALUE: R " + totalValue);
        System.out.println("AVERAGE PRODUCT PRICE: R " + averagePrice);
    }

    /**
     * Ends the application.
     */
    public void ExitApplication() {
        running = false;
        System.out.println();
        System.out.println("Thank you for using the Bright Future Technologies Application. Goodbye!");
    }

    // ---------- Helper methods (not required by name, but keep the class tidy) ----------

    private String getCategoryName(int choice) {
        switch (choice) {
            case 1: return "Desktop Computer";
            case 2: return "Laptop";
            case 3: return "Tablet";
            case 4: return "Printer";
            case 5: return "Gaming Console";
            default: return null;
        }
    }

    private Product findProductByCode(String code) {
        for (Product product : productList) {
            if (product.getCode().equalsIgnoreCase(code)) {
                return product;
            }
        }
        return null;
    }

    private void printProductDetails(Product product) {
        System.out.println("PRODUCT CODE:        " + product.getCode());
        System.out.println("PRODUCT NAME:        " + product.getName());
        System.out.println("PRODUCT CATEGORY:    " + product.getCategory());
        System.out.println("PRODUCT WARRANTY:    " + product.getWarranty());
        System.out.println("PRODUCT PRICE:       " + product.getPrice());
        System.out.println("PRODUCT STOCK LEVEL: " + product.getStockLevel());
        System.out.println("PRODUCT SUPPLIER:    " + product.getSupplier());
    }

    private ReportData buildReportData(Product product) {
        ReportData report = new ReportData();
        report.setProductCode(product.getCode());
        report.setProductName(product.getName());
        report.setProductCategory(product.getCategory());
        report.setProductWarranty(product.getWarranty());
        report.setProductPrice(product.getPrice());
        report.setProductStockLevel(product.getStockLevel());
        report.setProductSupplier(product.getSupplier());
        return report;
    }

    private double readPrice(String prompt) {
        double price = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt);
            try {
                price = Double.parseDouble(scanner.nextLine().trim());
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid price. Please enter a numeric value.");
            }
        }
        return price;
    }

    private int readStockLevel(String prompt) {
        int stock = 0;
        boolean valid = false;
        while (!valid) {
            System.out.print(prompt);
            try {
                stock = Integer.parseInt(scanner.nextLine().trim());
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid stock level. Please enter a whole number.");
            }
        }
        return stock;
    }
}