package com.main;

public abstract class Ecommerce { // absract class as well as the parent class
    public abstract boolean login(String username, String password);
    public abstract boolean register(String username, String email, String password);
    public abstract boolean product(int productId);
    public abstract boolean payment(double amount, double total);
    public abstract boolean logout(boolean loggedIn);
}