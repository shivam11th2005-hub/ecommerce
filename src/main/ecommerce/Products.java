package com.ecommerce;

public class Products {

    private String[] names = {"Laptop", "Mobile", "Headphones", "Keyboard"};
    private double[] prices = {45000, 15000, 1500, 800};

    public int getProductCount() {
        return names.length;
    }

    // returns price of the product, or -1 if product is not found
    public double searchProduct(String name) {
        for (int i = 0; i < names.length; i++) {
            if (names[i].equalsIgnoreCase(name)) {
                return prices[i];
            }
        }
        return -1;
    }
}
