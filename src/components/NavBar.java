package components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;

public class NavBar {

    private final BorderPane view;

    public NavBar(
        Runnable onHomeClick,
        Runnable onShopClick,
        Runnable onAccountClick,
        Runnable onCartClick
    ) {
        view = new BorderPane();
        view.getStyleClass().add("nav-bar");
        view.setPadding(new Insets(10, 16, 10, 16));
        view.setPrefHeight(48);
        view.setMinHeight(48);
        view.setMaxHeight(48);

        Label brand = createLink("emporium.", onHomeClick);
        brand.getStyleClass().remove("nav-link");
        brand.getStyleClass().add("brand");

        Label shop = createLink("shop", onShopClick);

        HBox navLinks = new HBox(24, shop);
        navLinks.setAlignment(Pos.CENTER);

        HBox rightIcons = new HBox(12, createAccountIcon(onAccountClick), createCartIcon(onCartClick));
        rightIcons.setAlignment(Pos.CENTER_RIGHT);

        view.setLeft(brand);
        view.setCenter(navLinks);
        view.setRight(rightIcons);

        BorderPane.setAlignment(brand, Pos.CENTER_LEFT);
        BorderPane.setAlignment(navLinks, Pos.CENTER);
        BorderPane.setAlignment(rightIcons, Pos.CENTER_RIGHT);
    }

    public BorderPane getView() {
        return view;
    }

    private Label createLink(String text, Runnable action) {
        Label label = new Label(text);
        label.getStyleClass().add("nav-link");
        label.setCursor(Cursor.HAND);
        label.setOnMouseClicked(e -> action.run());
        return label;
    }

    private StackPane createAccountIcon(Runnable action) {
        SVGPath account = new SVGPath();
        account.setContent("M224 224a96 96 0 1 0 0-192 96 96 0 0 0 0 192zm-67.2 35.2C83.2 259.2 24 318.4 24 392v8c0 13.3 10.7 24 24 24h352c13.3 0 24-10.7 24-24v-8c0-73.6-59.2-132.8-132.8-132.8H156.8z");
        account.setFill(Color.TRANSPARENT);
        account.setStroke(Color.WHITE);
        account.setStrokeWidth(24);
        account.setScaleX(0.035);
        account.setScaleY(0.035);

        StackPane wrapper = new StackPane(account);
        wrapper.getStyleClass().add("icon-wrapper");
        wrapper.setCursor(Cursor.HAND);
        wrapper.setOnMouseClicked(e -> action.run());
        return wrapper;
    }

    private StackPane createCartIcon(Runnable action) {
        SVGPath cart = new SVGPath();
        cart.setContent("M432 928a48 48 0 1 1 0-96 48 48 0 0 1 0 96zm320 0a48 48 0 1 1 0-96 48 48 0 0 1 0 96zM96 128a32 32 0 0 1 0-64h160a32 32 0 0 1 31.36 25.728L320.64 256H928a32 32 0 0 1 31.296 38.72l-96 448A32 32 0 0 1 832 768H384a32 32 0 0 1-31.36-25.728L229.76 128H96zm314.24 576h395.904l82.304-384H333.44l76.8 384z");
        cart.setFill(Color.WHITE);
        cart.setScaleX(0.016);
        cart.setScaleY(0.016);

        StackPane wrapper = new StackPane(cart);
        wrapper.getStyleClass().add("icon-wrapper");
        wrapper.setCursor(Cursor.HAND);
        wrapper.setOnMouseClicked(e -> action.run());
        return wrapper;
    }
}