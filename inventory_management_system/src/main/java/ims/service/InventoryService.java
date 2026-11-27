package ims.service;


import ims.entity.Inventory;
import ims.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional
    public void reserveStock(Long productId,
                             Long warehouseId,
                             int quantity) {

        Inventory inventory = inventoryRepository
                .findByProductAndWarehouseForUpdate(
                        productId, warehouseId
                )
                .orElseThrow(() ->
                        new IllegalArgumentException("Inventory not found")
                );

        inventory.reserveStock(quantity);
    }
}
