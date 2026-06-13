package com.ecommem1e221.inventory;

import java.util.List;

public final class InventoryModule {

    private InventoryModule() {}

    public static StockReceptionUseCase create(
            List<InventoryEventListener> listeners
    ) {
        return new InventoryService(
                new InventoryRepository(),
                listeners
        );
    }
}
