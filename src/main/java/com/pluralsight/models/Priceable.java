package com.pluralsight.models;
//any class that implements priceable
//must have the getPrice and getSummary
//interface methods are public and abstract
public interface Priceable {
    double getPrice();
    String getSummary();
}
