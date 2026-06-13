package com.ecommem1e221.inventory;

class InventoryRepository {

    void increaseStock(
            String productId,
            int quantity
    ) {

        System.out.println(
                "[Inventory] +" + quantity +
                " unités pour " +
                productId
        );
    }
}