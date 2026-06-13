package com.ecommem1e221.inventory;


public record StockReceivedEvent(
        String productId,
        int quantity
) {
}
