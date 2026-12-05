package ru.aks.retail.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import ru.aks.retail.model.InventoryEntry;
import ru.aks.retail.model.Item;
import ru.aks.retail.model.Store;

@Stateless
public class InventoryService {
    @PersistenceContext(unitName = "offlineRetailPU")
    private EntityManager entityManager;

    public List<InventoryEntry> findAll() {
        return entityManager.createQuery(
                "SELECT e FROM InventoryEntry e ORDER BY e.store.name, e.item.name", InventoryEntry.class)
                .getResultList();
    }

    public InventoryEntry save(InventoryEntry entry, Long storeId, Long itemId) {
        Store store = entityManager.find(Store.class, storeId);
        Item item = entityManager.find(Item.class, itemId);
        if (store == null || item == null) {
            throw new IllegalArgumentException("Магазин или товар не найден");
        }
        entry.setStore(store);
        entry.setItem(item);
        if (entry.getId() == null) {
            entityManager.persist(entry);
            return entry;
        }
        return entityManager.merge(entry);
    }

    public void delete(Long id) {
        InventoryEntry entry = entityManager.find(InventoryEntry.class, id);
        if (entry != null) entityManager.remove(entry);
    }
}
