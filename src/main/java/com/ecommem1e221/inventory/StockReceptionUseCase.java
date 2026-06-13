package com.ecommem1e221.inventory;

public interface StockReceptionUseCase {

    void receiveStock(
            String productId,
            int quantity
    );

}

