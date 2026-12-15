package com.main;

public class EcommerceService extends Ecommerce {
    private User user = new User("shiv@2027", "shiv@example.com", "2806@07");  // created user ka object

    // Login Module
    @Override
    public boolean login(String username, String password) {
        if (username.equals(user.getUsername()) && password.equals(user.getPassword())) {
            return true;
        } else {
            return false;
        }
    }
    // Registration Module
    @Override
    public boolean register(String username, String email, String password) {
        if (username.equals("")) {
            return false;
        } else if (email.contains("@") == false) {
            return false;
        } else if (email.contains(".") == false) {
            return false;
        } else if (password.length() < 6) {
            return false;
        } else {
            return true;
        }
    }
    // Products Module
    @Override
    public boolean product(int productId) {
        if (productId >= 1 && productId <= 30) {
            return true;
        } else {
            return false;
        }
    }
    // Payment Module
    @Override
    public boolean payment(double amount, double total) {
        if (amount == total && amount > 0) {
            return true;
        } else {
            return false;
        }
    }
    // Logout Module
    @Override
    public boolean logout(boolean loggedIn) {
        if (loggedIn == true) {
            return true;
        } else {
            return false;
        }
    }
}