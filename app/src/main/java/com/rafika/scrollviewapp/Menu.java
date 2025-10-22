package com.rafika.scrollviewapp;

public class Menu {
    private int image;
    private String name;
    private String description;
    private String price;
    private String category; // "food" atau "drink"

    public Menu(int image, String name, String description, String price, String category) {
        this.image = image;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
    }

    public int getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }
}