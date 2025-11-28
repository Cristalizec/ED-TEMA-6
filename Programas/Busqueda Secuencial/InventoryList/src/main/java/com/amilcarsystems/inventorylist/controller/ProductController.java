package com.amilcarsystems.inventorylist.controller;


import com.amilcarsystems.inventorylist.entity.Product;
import com.amilcarsystems.inventorylist.entity.ProductSearch;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ProductController {

    @FXML
    private ListView<String> listInventory;

    @FXML
    private TextField txtSearchId;

    @FXML
    private Label lblResult;

    private List<Product> inventory = new ArrayList<>();

    @FXML
    private void initialize() {
        generateInventory();
    }

    private void generateInventory() {
        String[] names = {"Laptop", "Mouse", "Keyboard", "Monitor", "USB", "Headset"};
        Random random = new Random();

        for (int i = 1; i <= 8; i++) {
            String id = "P" + i;
            String name = names[random.nextInt(names.length)];
            double price = random.nextInt(500) + 50;

            Product p = new Product(id, name, price);
            inventory.add(p);
            listInventory.getItems().add(p.toString());
        }
    }

    @FXML
    private void onSearch() {
        String id = txtSearchId.getText().trim();
        Product found = ProductSearch.search(inventory, id);

        if (found != null) {
            lblResult.setText("Encontrado: " + found);
        } else {
            lblResult.setText("Producto NO encontrado.");
        }
    }
}
