package com.ecommerce;

public class Logout {

    public String logout() {
        if (!Login.loggedIn) {
            return "No user is logged in";
        }
        Login.loggedIn = false;
        return "Logout successful";
    }
}