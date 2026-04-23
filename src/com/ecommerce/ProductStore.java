package com.ecommerce;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class ProductStore {

    // load jewelry products from dummyjson
    public ArrayList<Product> loadJewelry(int limit) {
        ArrayList<Product> items = new ArrayList<>();

        // validate limit
        if (limit <= 0) {
            return items;
        }

        HttpURLConnection connection = null;

        try {
            URL url = new URL("https://dummyjson.com/products/category/womens-jewellery");
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream())
            )) {
                StringBuilder response = new StringBuilder();
                String line;

                // read api response
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }

                JsonObject root = JsonParser.parseString(response.toString()).getAsJsonObject();
                JsonArray products = root.getAsJsonArray("products");

                // convert json data into product objects
                for (int i = 0; i < products.size(); i++) {
                    JsonObject item = products.get(i).getAsJsonObject();

                    int id = item.get("id").getAsInt();
                    String name = item.get("title").getAsString();
                    double price = item.get("price").getAsDouble();
                    String description = item.get("description").getAsString();

                    Product product = new Product(
                        id,
                        name,
                        price,
                        "jewelry",
                        "",
                        description
                    );

                    items.add(product);

                    if (items.size() == limit) {
                        break;
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("error loading jewelry: " + e.getMessage());
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }

        // add fallback products if api returns too few
        while (items.size() < limit) {
            int id = 1000 + items.size();

            items.add(new Product(
                id,
                "jewelry item " + id,
                29.99 + items.size(),
                "jewelry",
                "",
                "sample jewelry description"
            ));
        }

        return items;
    }
}