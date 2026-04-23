package components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class PopUp {

    // show cart popup after adding item
    public static void showAddedDialog(String text, Runnable onViewCart, Runnable onContinue) {

        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("cart");

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Label message = new Label(text);

        Button viewCart = new Button("view cart");
        viewCart.setOnAction(e -> {
            dialog.close();
            onViewCart.run();
        });

        Button continueShopping = new Button("continue shopping");
        continueShopping.setOnAction(e -> {
            dialog.close();
            onContinue.run();
        });

        root.getChildren().addAll(message, viewCart, continueShopping);

        Scene scene = new Scene(root, 240, 150);
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    // show popup if user is not logged in
    public static void showLoginRequiredDialog(Runnable onRedirect, Runnable onClose) {

        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("login required");

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Label message = new Label("you must be logged in to start your order.");
        message.setWrapText(true);

        Button goToAccount = new Button("go to account");
        goToAccount.setOnAction(e -> {
            dialog.close();
            onRedirect.run();
        });

        Button close = new Button("close");
        close.setOnAction(e -> {
            dialog.close();
            onClose.run();
        });

        root.getChildren().addAll(message, goToAccount, close);

        Scene scene = new Scene(root, 280, 170);
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    // show popup before deleting product from cart
    public static void showDeleteConfirmDialog(String productName, Runnable onConfirm, Runnable onCancel) {

        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("remove item");

        VBox root = new VBox(12);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Label message = new Label("remove \"" + productName + "\" from cart?");
        message.setWrapText(true);

        Button confirm = new Button("remove");
        confirm.setOnAction(e -> {
            dialog.close();
            onConfirm.run();
        });

        Button cancel = new Button("cancel");
        cancel.setOnAction(e -> {
            dialog.close();
            onCancel.run();
        });

        root.getChildren().addAll(message, confirm, cancel);

        Scene scene = new Scene(root, 300, 170);
        dialog.setScene(scene);
        dialog.showAndWait();
    }
}