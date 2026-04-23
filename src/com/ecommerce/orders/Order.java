package com.ecommerce.orders;

import java.util.ArrayList;
import com.ecommerce.Customer;
import com.ecommerce.Product;

public class Order {

    // order fields
    private String orderId;
    private Customer customer;
    private ArrayList<Product> products;
    private double orderTotal;
    private String status;

    // default constructor
    public Order() {
        products = new ArrayList<>();
        status = "pending";
    }

    // full constructor
    public Order(String orderId, Customer customer, ArrayList<Product> products) {
        this.products = new ArrayList<>();
        this.status = "pending";

        if (orderId != null && !orderId.trim().isEmpty()) {
            this.orderId = orderId;
        }

        if (customer != null) {
            this.customer = customer;
        }

        if (products != null) {
            this.products = products;
        }

        this.orderTotal = calculateOrderTotal();
    }

    // getters
    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public double getOrderTotal() {
        return orderTotal;
    }

    public String getStatus() {
        return status;
    }

    // update order status
    public void updateStatus(String status) {
        if (status != null && !status.trim().isEmpty()) {
            this.status = status;
        }
    }

    // calculate total price
    private double calculateOrderTotal() {
        double total = 0;

        if (products != null) {
            for (Product product : products) {
                total += product.getPrice();
            }
        }

        return total;
    }

    // generate order summary text
    public String getSummary() {
        StringBuilder summary = new StringBuilder();

        summary.append("order id: ").append(orderId).append("\n");

        if (customer != null) {
            summary.append("customer: ").append(customer.getName()).append("\n");
        } else {
            summary.append("customer: unknown\n");
        }

        summary.append("status: ").append(status).append("\n");
        summary.append("items:\n");

        if (products != null && !products.isEmpty()) {
            for (Product product : products) {
                summary.append("- ").append(product.getInfo()).append("\n");
            }
        } else {
            summary.append("- no items\n");
        }

        summary.append("total: $").append(String.format("%.2f", orderTotal));

        return summary.toString();
    }
}