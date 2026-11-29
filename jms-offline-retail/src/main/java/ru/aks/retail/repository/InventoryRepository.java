package ru.aks.retail.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.aks.retail.model.InventoryEntry;

public interface InventoryRepository extends JpaRepository<InventoryEntry, Long> {
    List<InventoryEntry> findByStoreId(Long storeId);
    List<InventoryEntry> findByItemId(Long itemId);
}
