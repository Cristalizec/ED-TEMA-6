package com.amilcarsystems.inventorylist.entity;

import java.util.List;

public class ProductSearch {
    public static Product search(List<Product> products, String targetId) {
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(targetId)) {
                return p; // Encontrado
            }
        }
        return null; // No encontrado
    }
}
