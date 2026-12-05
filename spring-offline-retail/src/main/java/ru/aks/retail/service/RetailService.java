package ru.aks.retail.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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

    public RetailService(StoreRepository stores, ItemRepository items, InventoryRepository inventory) {
        this.stores = stores;
        this.items = items;
        this.inventory = inventory;
    }

    public List<Store> stores() { return stores.findAll(); }
    public List<Item> items() { return items.findAll(); }
    public List<InventoryEntry> inventory() { return inventory.findAll(); }
    public Store store(Long id) { return stores.findById(id).orElseThrow(); }
    public Item item(Long id) { return items.findById(id).orElseThrow(); }
    public InventoryEntry inventoryEntry(Long id) { return inventory.findById(id).orElseThrow(); }

    @Transactional
    public void saveStore(Store form) {
        Store store = form.getId() == null ? new Store() : store(form.getId());
        store.setName(form.getName().trim());
        store.setAddress(clean(form.getAddress()));
        store.setPhone(clean(form.getPhone()));
        stores.save(store);
    }

    @Transactional
    public void deleteStore(Long id) { stores.deleteById(id); }

    @Transactional
    public void saveItem(Item form) {
        Item item = form.getId() == null ? new Item() : item(form.getId());
        item.setName(form.getName().trim());
        item.setSku(form.getSku().trim());
        item.setCategory(clean(form.getCategory()));
        items.save(item);
    }

    @Transactional
    public void deleteItem(Long id) { items.deleteById(id); }

    @Transactional
    public void saveInventory(InventoryForm form) {
        InventoryEntry entry = form.getId() == null ? new InventoryEntry() : inventoryEntry(form.getId());
        entry.setStore(store(form.getStoreId()));
        entry.setItem(item(form.getItemId()));
        entry.setQuantity(form.getQuantity());
        entry.setUnitPrice(form.getUnitPrice());
        inventory.save(entry);
    }

    @Transactional
    public void deleteInventory(Long id) { inventory.deleteById(id); }

    private String clean(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
