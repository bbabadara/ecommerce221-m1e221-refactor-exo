package com.ecommem1e221.inventory;

import java.util.List;

class InventoryService  implements StockReceptionUseCase {

    private final InventoryRepository repository;

    private final List<InventoryEventListener> listeners;

    InventoryService(InventoryRepository repository, List<InventoryEventListener> listeners) {
        this.repository = repository;
        this.listeners = listeners;
    }

    @Override
    public void receiveStock(
            String productId,
            int quantity
    ) {

        repository.increaseStock(
                productId,
                quantity
        );

        StockReceivedEvent event =
                new StockReceivedEvent(
                        productId,
                        quantity
                );

        for (InventoryEventListener listener
                : listeners) {

            listener.onStockReceived(event);
        }
    }
}
