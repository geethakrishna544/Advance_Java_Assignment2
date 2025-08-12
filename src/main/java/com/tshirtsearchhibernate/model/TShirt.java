package com.tshirtsearchhibernate.model;

import javax.persistence.*;

@Entity
@Table(name = "tshirt")
public class TShirt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String color;
    private String gender;
    private String size;
    private double price;
    private double rating;
    private boolean available;
    private String brand;

    public TShirt() {}

    public TShirt(String name, String color, String gender, String size, double price, double rating, boolean available, String brand) {
        this.name = name;
        this.color = color;
        this.gender = gender;
        this.size = size;
        this.price = price;
        this.rating = rating;
        this.available = available;
        this.brand = brand;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getColor() { return color; }
    public String getGender() { return gender; }
    public String getSize() { return size; }
    public double getPrice() { return price; }
    public double getRating() { return rating; }
    public boolean isAvailable() { return available; }
    public String getBrand() { return brand; }

    public void setName(String name) { this.name = name; }
    public void setColor(String color) { this.color = color; }
    public void setGender(String gender) { this.gender = gender; }
    public void setSize(String size) { this.size = size; }
    public void setPrice(double price) { this.price = price; }
    public void setRating(double rating) { this.rating = rating; }
    public void setAvailable(boolean available) { this.available = available; }
    public void setBrand(String brand) { this.brand = brand; }

    @Override
    public String toString() {
        return String.format("%d | %s | %s | %s | %s | %.2f | %.1f | %s", id, brand, name, color, size, price, rating, available?"Available":"Not Available");
    }
}