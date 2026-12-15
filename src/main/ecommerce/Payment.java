
package com.ecommerce;

public class Payment {

    public String pay(double amount, String method) {
        if (amount <= 0) {
            return "Invalid amount";
        }
        if (method.equalsIgnoreCase("UPI") ||
            method.equalsIgnoreCase("Card") ||
            method.equalsIgnoreCase("COD")) {
            return "Payment successful via " + method;
        }
        return "Invalid payment method";
    }
}