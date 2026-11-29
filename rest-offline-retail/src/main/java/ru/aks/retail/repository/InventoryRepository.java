package ru.aks.retail.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.aks.retail.model.InventoryEntry;

public interface InventoryRepository extends JpaRepository<InventoryEntry, Long> {
}
