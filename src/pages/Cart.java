package pages;

import com.ecommerce.Customer;
import com.ecommerce.Product;

import components.PopUp;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.SVGPath;
import javafx.scene.paint.Color;
import javafx.scene.Cursor;

public class Cart {

    private final Customer customer;
    private final Runnable onPlaceOrder;

    public Cart(Customer customer, Runnable onPlaceOrder) {
        this.customer = customer;
        this.onPlaceOrder = onPlaceOrder;
    }

    public Node getView() {

        VBox content = new VBox(12);
        content.setPadding(new Insets(40, 24, 40, 24));
        content.getStyleClass().add("page-root");

        Label title = new Label("cart");
        title.getStyleClass().add("page-title");

        content.getChildren().add(title);

        // not logged in
        if (customer == null) {
            Label login = new Label("please log in first");
            login.getStyleClass().add("hero-text");

            content.getChildren().add(login);
            return wrapScroll(content);
        }

        // empty cart
        if (customer.getShoppingCart().isEmpty()) {
            Label empty = new Label("your cart is empty");
            empty.getStyleClass().add("hero-text");

            content.getChildren().add(empty);
            return wrapScroll(content);
        }

        // cart items
        for (Product product : customer.getShoppingCart()) {

            VBox card = new VBox(6);
            card.getStyleClass().add("product-card");
            card.setPadding(new Insets(10));

            Label name = new Label(product.getName());
            name.getStyleClass().add("card-title");

            Label desc = new Label(product.getDescription());
            desc.getStyleClass().add("card-desc");
            desc.setWrapText(true);

            Label price = new Label("$" + String.format("%.2f", product.getPrice()));
            price.getStyleClass().add("card-price");

            StackPane removeIcon = createTrashIcon(() -> {
                PopUp.showDeleteConfirmDialog(
                    product.getName(),
                    () -> {
                        customer.removeProduct(product);

                        System.out.println("\n[remove from cart]");
                        System.out.println("removed: " + product.getInfo());
                    },
                    () -> {
                        // no action on cancel
                    }
                );

                // refresh cart after popup closes
                content.getChildren().setAll(new Cart(customer, onPlaceOrder).getView());
            });

            HBox bottomRow = new HBox();
            bottomRow.setSpacing(10);

            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            bottomRow.getChildren().addAll(spacer, removeIcon);

            card.getChildren().addAll(name, desc, price, bottomRow);
            content.getChildren().add(card);
        }

        Label total = new Label("total: $" + String.format("%.2f", customer.calculateTotal()));
        total.getStyleClass().add("card-price");

        javafx.scene.control.Button place = new javafx.scene.control.Button("place order");
        place.setOnAction(e -> onPlaceOrder.run());

        content.getChildren().addAll(total, place);

        return wrapScroll(content);
    }

    // helper method to apply scroll
    private ScrollPane wrapScroll(VBox content) {
        ScrollPane scroll = new ScrollPane(content);

        scroll.setFitToWidth(true);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.getStyleClass().add("shop-scroll");

        return scroll;
    }

    // create trash icon button
    private StackPane createTrashIcon(Runnable action) {
        SVGPath trash = new SVGPath();

        // simple trash can svg path
        trash.setContent("M3 6h18M8 6v12m4-12v12m4-12v12M5 6l1 14a2 2 0 0 0 2 2h8a2 2 0 0 0 2-2l1-14M9 6V4a1 1 0 0 1 1-1h4a1 1 0 0 1 1 1v2");

        trash.setFill(Color.TRANSPARENT);
        trash.setStroke(Color.BLACK);
        trash.setStrokeWidth(1.8);

        trash.setScaleX(0.9);
        trash.setScaleY(0.9);

        StackPane wrapper = new StackPane(trash);
        wrapper.setPrefSize(20, 20);
        wrapper.setMinSize(20, 20);
        wrapper.setMaxSize(20, 20);
        wrapper.setCursor(Cursor.HAND);

        wrapper.setOnMouseClicked(e -> action.run());

        return wrapper;
    }
}