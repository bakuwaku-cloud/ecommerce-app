package com.ecommerce;

public class Product {

    // product fields
    private int productId;
    private String name;
    private double price;
    private String type;
    private String imageUrl;
    private String description;

    // default constructor
    public Product() {
    }

    // full constructor
    public Product(int productId, String name, double price, String type, String imageUrl, String description) {
        setProductId(productId);
        setName(name);
        setPrice(price);
        setType(type);
        setImageUrl(imageUrl);
        setDescription(description);
    }

    // getters and setters

    public int getProductId() {
        return productId;
    }

    // only allow positive product id
    public void setProductId(int productId) {
        if (productId > 0) {
            this.productId = productId;
        }
    }

    public String getName() {
        return name;
    }

    // only allow non-empty name
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public double getPrice() {
        return price;
    }

    // only allow positive price
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public String getType() {
        return type;
    }

    // only allow non-empty type
    public void setType(String type) {
        if (type != null && !type.trim().isEmpty()) {
            this.type = type;
        }
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        if (imageUrl != null) {
            this.imageUrl = imageUrl;
        }
    }

    public String getDescription() {
        return description;
    }

    // only allow non-empty description
    public void setDescription(String description) {
        if (description != null && !description.trim().isEmpty()) {
            this.description = description;
        }
    }

    // return formatted product info
    public String getInfo() {
        return name + " - $" + String.format("%.2f", price) + " - " + type;
    }
}