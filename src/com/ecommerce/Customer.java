package com.ecommerce;

import java.util.ArrayList;
import com.ecommerce.orders.Order;

public class Customer {

    // customer fields
    private String customerId;
    private String name;
    private ArrayList<Product> shoppingCart;
    private ArrayList<Order> orders;

    // default constructor
    public Customer() {
        shoppingCart = new ArrayList<>();
        orders = new ArrayList<>();
    }

    // constructor with values
    public Customer(String customerId, String name) {
        shoppingCart = new ArrayList<>();
        orders = new ArrayList<>();

        setCustomerId(customerId);
        setName(name);
    }

    public String getCustomerId() {
        return customerId;
    }

    // only allow non-empty customer id
    public void setCustomerId(String customerId) {
        if (customerId != null && !customerId.trim().isEmpty()) {
            this.customerId = customerId;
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

    public ArrayList<Product> getShoppingCart() {
        return shoppingCart;
    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

    // add product to cart
    public void addProduct(Product product) {
        if (product != null) {
            shoppingCart.add(product);
        }
    }

    // remove product from cart
    public void removeProduct(Product product) {
        if (product != null) {
            shoppingCart.remove(product);
        }
    }

    // calculate total price of cart
    public double calculateTotal() {
        double total = 0;

        for (Product product : shoppingCart) {
            total += product.getPrice();
        }

        return total;
    }

    // place order and save it
    public Order placeOrder(String orderId) {

        // do not place empty orders
        if (shoppingCart.isEmpty()) {
            return null;
        }

        // require valid order id
        if (orderId == null || orderId.trim().isEmpty()) {
            return null;
        }

        ArrayList<Product> orderItems = new ArrayList<>(shoppingCart);

        Order order = new Order(orderId, this, orderItems);
        order.updateStatus("on the way");

        orders.add(order);
        shoppingCart.clear();

        return order;
    }
}