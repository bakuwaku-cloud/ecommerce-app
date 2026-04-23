package pages;

import com.ecommerce.Customer;
import com.ecommerce.Product;
import com.ecommerce.orders.Order;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class Account {

    private final Customer customer;
    private final Consumer<String> onLogin;

    // constructor
    public Account(Customer customer, Consumer<String> onLogin) {
        this.customer = customer;
        this.onLogin = onLogin;
    }

    // main view
    public Node getView() {

        VBox root = new VBox(16);
        root.setPadding(new Insets(40, 24, 40, 24));
        root.getStyleClass().add("page-root");

        // not logged in
        if (customer == null) {

            Label title = new Label("account");
            title.getStyleClass().add("page-title");

            Label prompt = new Label("login / sign up with your name");
            prompt.getStyleClass().add("hero-text");

            TextField nameField = new TextField();
            nameField.setPromptText("enter name");

            Button submit = new Button("continue");

            submit.setOnAction(e -> {
                String name = nameField.getText().trim();

                if (!name.isEmpty()) {
                    onLogin.accept(name);
                }
            });

            root.getChildren().addAll(title, prompt, nameField, submit);
            return root;
        }

        // logged in
        Label title = new Label("account");
        title.getStyleClass().add("page-title");

        Label userLabel = new Label("logged in as: " + customer.getName());
        userLabel.getStyleClass().add("user-label");

        root.getChildren().addAll(title, userLabel);

        // orders section
        Label ordersTitle = new Label("current orders");
        ordersTitle.getStyleClass().add("section-title");
        root.getChildren().add(ordersTitle);

        // no orders
        if (customer.getOrders().isEmpty()) {

            Label none = new Label("no current orders");
            none.getStyleClass().add("hero-text");

            root.getChildren().add(none);
            return root;
        }

        // show orders
        for (Order order : customer.getOrders()) {

            VBox card = new VBox(10);
            card.getStyleClass().add("order-card");
            card.setPadding(new Insets(14));

            Label id = new Label("order id: " + order.getOrderId());
            id.getStyleClass().add("order-heading");

            Label status = new Label("status: " + order.getStatus());
            status.getStyleClass().add("order-status");

            Label itemsTitle = new Label("items in this order");
            itemsTitle.getStyleClass().add("order-subheading");

            VBox itemsBox = new VBox(6);
            itemsBox.getStyleClass().add("order-items-box");

            for (Product product : order.getProducts()) {
                Label item = new Label(
                    product.getName() + " - $" + String.format("%.2f", product.getPrice())
                );
                item.getStyleClass().add("order-item");
                itemsBox.getChildren().add(item);
            }

            Label total = new Label("total: $" + String.format("%.2f", order.getOrderTotal()));
            total.getStyleClass().add("order-total");

            card.getChildren().addAll(id, status, itemsTitle, itemsBox, total);
            root.getChildren().add(card);
        }

        return root;
    }
}