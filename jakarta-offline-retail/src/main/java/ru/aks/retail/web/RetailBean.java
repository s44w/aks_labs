package ru.aks.retail.web;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import ru.aks.retail.model.InventoryEntry;
import ru.aks.retail.model.Item;
import ru.aks.retail.model.Store;
import ru.aks.retail.service.InventoryService;
import ru.aks.retail.service.ItemService;
import ru.aks.retail.service.StoreService;

@Named
@ViewScoped
public class RetailBean implements Serializable {
    private static final long serialVersionUID = 1L;

    @EJB private StoreService storeService;
    @EJB private ItemService itemService;
    @EJB private InventoryService inventoryService;

    private List<Store> stores;
    private List<Item> items;
    private List<InventoryEntry> inventory;

    private Long storeId;
    private String storeName;
    private String storeAddress;
    private String storePhone;
    private Long itemId;
    private String itemName;
    private String itemSku;
    private String itemCategory;
    private Long inventoryId;
    private Long inventoryStoreId;
    private Long inventoryItemId;
    private Integer quantity;
    private BigDecimal unitPrice;

    @PostConstruct
    public void load() { refresh(); }

    public void refresh() {
        stores = storeService.findAll();
        items = itemService.findAll();
        inventory = inventoryService.findAll();
    }

    public void saveStore() {
        Store store = new Store();
        store.setId(storeId);
        store.setName(storeName.trim());
        store.setAddress(clean(storeAddress));
        store.setPhone(clean(storePhone));
        storeService.save(store);
        resetStore();
        refresh();
        message("Магазин сохранён");
    }

    public void editStore(Store store) {
        storeId = store.getId(); storeName = store.getName();
        storeAddress = store.getAddress(); storePhone = store.getPhone();
    }

    public void deleteStore(Long id) {
        storeService.delete(id); refresh(); message("Магазин удалён");
    }

    public void resetStore() { storeId = null; storeName = null; storeAddress = null; storePhone = null; }

    public void saveItem() {
        Item item = new Item();
        item.setId(itemId);
        item.setName(itemName.trim());
        item.setSku(itemSku.trim());
        item.setCategory(clean(itemCategory));
        itemService.save(item);
        resetItem();
        refresh();
        message("Товар сохранён");
    }

    public void editItem(Item item) {
        itemId = item.getId(); itemName = item.getName(); itemSku = item.getSku(); itemCategory = item.getCategory();
    }

    public void deleteItem(Long id) {
        itemService.delete(id); refresh(); message("Товар удалён");
    }

    public void resetItem() { itemId = null; itemName = null; itemSku = null; itemCategory = null; }

    public void saveInventory() {
        InventoryEntry entry = new InventoryEntry();
        entry.setId(inventoryId);
        entry.setQuantity(quantity);
        entry.setUnitPrice(unitPrice);
        inventoryService.save(entry, inventoryStoreId, inventoryItemId);
        resetInventory();
        refresh();
        message("Остаток сохранён");
    }

    public void editInventory(InventoryEntry entry) {
        inventoryId = entry.getId(); inventoryStoreId = entry.getStore().getId();
        inventoryItemId = entry.getItem().getId(); quantity = entry.getQuantity(); unitPrice = entry.getUnitPrice();
    }

    public void deleteInventory(Long id) {
        inventoryService.delete(id); refresh(); message("Запись об остатке удалена");
    }

    public void resetInventory() {
        inventoryId = null; inventoryStoreId = null; inventoryItemId = null; quantity = null; unitPrice = null;
    }

    private String clean(String value) { return value == null || value.isBlank() ? null : value.trim(); }
    private void message(String text) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, text, null));
    }

    public List<Store> getStores() { return stores; }
    public List<Item> getItems() { return items; }
    public List<InventoryEntry> getInventory() { return inventory; }
    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }
    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName; }
    public String getStoreAddress() { return storeAddress; }
    public void setStoreAddress(String storeAddress) { this.storeAddress = storeAddress; }
    public String getStorePhone() { return storePhone; }
    public void setStorePhone(String storePhone) { this.storePhone = storePhone; }
    public Long getItemId() { return itemId; }
    public void setItemId(Long itemId) { this.itemId = itemId; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getItemSku() { return itemSku; }
    public void setItemSku(String itemSku) { this.itemSku = itemSku; }
    public String getItemCategory() { return itemCategory; }
    public void setItemCategory(String itemCategory) { this.itemCategory = itemCategory; }
    public Long getInventoryId() { return inventoryId; }
    public void setInventoryId(Long inventoryId) { this.inventoryId = inventoryId; }
    public Long getInventoryStoreId() { return inventoryStoreId; }
    public void setInventoryStoreId(Long inventoryStoreId) { this.inventoryStoreId = inventoryStoreId; }
    public Long getInventoryItemId() { return inventoryItemId; }
    public void setInventoryItemId(Long inventoryItemId) { this.inventoryItemId = inventoryItemId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
}
