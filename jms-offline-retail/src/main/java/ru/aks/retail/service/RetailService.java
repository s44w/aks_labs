package ru.aks.retail.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.aks.retail.messaging.ChangePublisher;
import ru.aks.retail.model.InventoryEntry;
import ru.aks.retail.model.Item;
import ru.aks.retail.model.Store;
import ru.aks.retail.repository.InventoryRepository;
import ru.aks.retail.repository.ItemRepository;
import ru.aks.retail.repository.StoreRepository;
import ru.aks.retail.web.InventoryForm;

@Service
public class RetailService {
    private final StoreRepository stores;
    private final ItemRepository items;
    private final InventoryRepository inventory;
    private final ChangePublisher changes;

    public RetailService(StoreRepository stores, ItemRepository items, InventoryRepository inventory,
                         ChangePublisher changes) {
        this.stores = stores;
        this.items = items;
        this.inventory = inventory;
        this.changes = changes;
    }

    public List<Store> stores() { return stores.findAll(); }
    public List<Item> items() { return items.findAll(); }
    public List<InventoryEntry> inventory() { return inventory.findAll(); }
    public Store store(Long id) { return stores.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
    public Item item(Long id) { return items.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }
    public InventoryEntry inventoryEntry(Long id) { return inventory.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)); }

    @Transactional
    public Store saveStore(Store form) {
        boolean creating = form.getId() == null;
        Store store = form.getId() == null ? new Store() : store(form.getId());
        store.setName(form.getName().trim());
        store.setAddress(clean(form.getAddress()));
        store.setPhone(clean(form.getPhone()));
        Store saved = stores.save(store);
        changes.publishAfterCommit(creating ? "INSERT" : "UPDATE", "Store", saved.getId(),
                storeDetails(saved), null);
        return saved;
    }

    @Transactional
    public void deleteStore(Long id) {
        Store store = store(id);
        for (InventoryEntry entry : inventory.findByStoreId(id)) {
            inventory.delete(entry);
            changes.publishAfterCommit("DELETE", "InventoryEntry", entry.getId(), inventoryDetails(entry), null);
        }
        stores.delete(store);
        changes.publishAfterCommit("DELETE", "Store", id, storeDetails(store), null);
    }

    @Transactional
    public Item saveItem(Item form) {
        boolean creating = form.getId() == null;
        Item item = form.getId() == null ? new Item() : item(form.getId());
        item.setName(form.getName().trim());
        item.setSku(form.getSku().trim());
        item.setCategory(clean(form.getCategory()));
        Item saved = items.save(item);
        changes.publishAfterCommit(creating ? "INSERT" : "UPDATE", "Item", saved.getId(),
                itemDetails(saved), null);
        return saved;
    }

    @Transactional
    public void deleteItem(Long id) {
        Item item = item(id);
        for (InventoryEntry entry : inventory.findByItemId(id)) {
            inventory.delete(entry);
            changes.publishAfterCommit("DELETE", "InventoryEntry", entry.getId(), inventoryDetails(entry), null);
        }
        items.delete(item);
        changes.publishAfterCommit("DELETE", "Item", id, itemDetails(item), null);
    }

    @Transactional
    public InventoryEntry saveInventory(InventoryForm form) {
        boolean creating = form.getId() == null;
        InventoryEntry entry = form.getId() == null ? new InventoryEntry() : inventoryEntry(form.getId());
        entry.setStore(store(form.getStoreId()));
        entry.setItem(item(form.getItemId()));
        entry.setQuantity(form.getQuantity());
        entry.setUnitPrice(form.getUnitPrice());
        InventoryEntry saved = inventory.save(entry);
        changes.publishAfterCommit(creating ? "INSERT" : "UPDATE", "InventoryEntry", saved.getId(),
                inventoryDetails(saved), saved.getQuantity());
        return saved;
    }

    @Transactional
    public void deleteInventory(Long id) {
        InventoryEntry entry = inventoryEntry(id);
        inventory.delete(entry);
        changes.publishAfterCommit("DELETE", "InventoryEntry", id, inventoryDetails(entry), null);
    }

    private String storeDetails(Store store) {
        return "name=" + store.getName() + ", address=" + store.getAddress() + ", phone=" + store.getPhone();
    }

    private String itemDetails(Item item) {
        return "name=" + item.getName() + ", sku=" + item.getSku() + ", category=" + item.getCategory();
    }

    private String inventoryDetails(InventoryEntry entry) {
        return "storeId=" + entry.getStore().getId() + ", itemId=" + entry.getItem().getId()
                + ", quantity=" + entry.getQuantity() + ", unitPrice=" + entry.getUnitPrice();
    }

    private String clean(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
