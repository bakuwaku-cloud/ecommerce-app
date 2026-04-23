import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import components.NavBar;
import components.PopUp;

import com.ecommerce.Customer;
import com.ecommerce.Product;
import com.ecommerce.ProductStore;
import com.ecommerce.orders.Order;

import pages.Account;
import pages.Cart;
import pages.HomePage;
import pages.Shop;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class App extends Application {

    private StackPane contentArea;
    private final Map<String, Supplier<Node>> routes = new HashMap<>();
    private ProductStore store;
    private Customer currentUser;
    private int orderCount = 1;

    @Override
    public void start(Stage stage) {
        store = new ProductStore();

        runDemo();
        registerRoutes();

        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        NavBar navBar = new NavBar(
            this::showHomePage,
            this::showShopPage,
            this::showAccountPage,
            this::showCartPage
        );

        contentArea = new StackPane();

        root.setTop(navBar.getView());
        root.setCenter(contentArea);

        showHomePage();

        Scene scene = new Scene(root, 980, 540);
        scene.getStylesheets().add(getClass().getResource("/resources/style.css").toExternalForm());

        stage.setTitle("Emporium");
        stage.setScene(scene);
        stage.show();
    }

    private void runDemo() {
        System.out.println("\n[demo start]");

        try {
            var demoProducts = store.loadJewelry(3);
            Customer demoCustomer = new Customer("demo1", "demo user");

            System.out.println("products:");
            for (Product product : demoProducts) {
                System.out.println("- " + product.getInfo());
            }

            if (!demoProducts.isEmpty()) {
                demoCustomer.addProduct(demoProducts.get(0));
            }

            if (demoProducts.size() > 1) {
                demoCustomer.addProduct(demoProducts.get(1));
            }

            System.out.println("\ncustomer:");
            System.out.println("name: " + demoCustomer.getName());
            System.out.println("cart total: $" + String.format("%.2f", demoCustomer.calculateTotal()));

            Order demoOrder = demoCustomer.placeOrder("demo-order-1");

            if (demoOrder != null) {
                System.out.println("\norder summary:");
                System.out.println(demoOrder.getSummary());
            }

        } catch (Exception e) {
            System.out.println("demo error: " + e.getMessage());
        }
    }

    private void registerRoutes() {
        routes.put("home", () -> new HomePage().getView());
        routes.put("shop", () -> new Shop(store, this::handleAddToCart).getView());
        routes.put("account", () -> new Account(currentUser, this::handleLogin).getView());
        routes.put("cart", () -> new Cart(currentUser, this::placeOrder).getView());
    }

    private void navigate(String route) {
        Supplier<Node> pageSupplier = routes.get(route);

        if (pageSupplier != null) {
            contentArea.getChildren().setAll(pageSupplier.get());
        } else {
            System.out.println("route not found: " + route);
        }
    }

    private void handleLogin(String name) {
        currentUser = new Customer("c1", name);

        System.out.println("\n[user login]");
        System.out.println("name: " + currentUser.getName());

        showAccountPage();
    }

    private void handleAddToCart(Product product) {
        if (currentUser == null) {
            System.out.println("\n[login required]");

            PopUp.showLoginRequiredDialog(
                this::showAccountPage,
                this::showShopPage
            );
            return;
        }

        currentUser.addProduct(product);

        System.out.println("\n[add to cart]");
        System.out.println("item: " + product.getInfo());

        PopUp.showAddedDialog(
            "added to cart",
            this::showCartPage,
            this::showShopPage
        );
    }

    private void placeOrder() {
        if (currentUser == null) {
            showAccountPage();
            return;
        }

        if (currentUser.getShoppingCart().isEmpty()) {
            System.out.println("\n[order attempt]");
            System.out.println("cart is empty");
            return;
        }

        String orderId = "o" + orderCount;
        orderCount++;

        System.out.println("\n[placing order]");
        System.out.println("order id: " + orderId);

        Order order = currentUser.placeOrder(orderId);

        if (order != null) {
            System.out.println("\n[order confirmed]");
            System.out.println(order.getSummary());

            // 🔥 redirect to account instead of confirm page
            showAccountPage();
        }
    }

    private void showHomePage() {
        navigate("home");
    }

    private void showShopPage() {
        navigate("shop");
    }

    private void showAccountPage() {
        navigate("account");
    }

    private void showCartPage() {
        navigate("cart");
    }

    public static void main(String[] args) {
        launch(args);
    }
}