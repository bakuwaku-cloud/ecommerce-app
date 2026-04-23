package pages;

import com.ecommerce.Product;
import com.ecommerce.ProductStore;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.function.Consumer;

public class Shop {

    private final ProductStore store;
    private final Consumer<Product> onAddToCart;

    // constructor
    public Shop(ProductStore store, Consumer<Product> onAddToCart) {
        this.store = store;
        this.onAddToCart = onAddToCart;
    }

    // main view
    public Node getView() {

        VBox content = new VBox(16);
        content.setPadding(new Insets(30, 24, 40, 24));
        content.getStyleClass().add("page-root");

        Label title = new Label("shop jewelry");
        title.getStyleClass().add("page-title");

        Label subtitle = new Label("browse featured jewelry");
        subtitle.getStyleClass().add("hero-text");

        TilePane grid = new TilePane();
        grid.setHgap(14);
        grid.setVgap(14);
        grid.setPrefColumns(5);

        ArrayList<Product> items = store.loadJewelry(25);

        for (Product product : items) {
            grid.getChildren().add(makeCard(product));
        }

        content.getChildren().addAll(title, subtitle, grid);

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.getStyleClass().add("shop-scroll");

        return scroll;
    }

    // make one product card
    private VBox makeCard(Product product) {
        VBox card = new VBox(8);
        card.getStyleClass().add("product-card");
        card.setPadding(new Insets(12));
        card.setPrefWidth(165);
        card.setMinWidth(165);
        card.setMaxWidth(165);

        Label name = new Label(product.getName());
        name.getStyleClass().add("card-title");
        name.setWrapText(true);

        Label desc = new Label(product.getDescription());
        desc.getStyleClass().add("card-desc");
        desc.setWrapText(true);

        Label price = new Label("$" + String.format("%.2f", product.getPrice()));
        price.getStyleClass().add("card-price");

        VBox spacer = new VBox();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button add = new Button("add to cart");
        add.getStyleClass().add("cart-button");
        add.setMaxWidth(Double.MAX_VALUE);
        add.setOnAction(e -> onAddToCart.accept(product));

        card.getChildren().addAll(name, desc, price, spacer, add);
        return card;
    }
}