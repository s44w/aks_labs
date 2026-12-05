package ru.aks.retail.web;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import java.math.BigDecimal;
import java.util.List;
import ru.aks.retail.model.InventoryEntry;
import ru.aks.retail.model.Item;
import ru.aks.retail.model.Store;

public final class ApiDtos {
    private ApiDtos() {}

    @JacksonXmlRootElement(localName = "store")
    public record StoreDto(Long id, String name, String address, String phone) {
        public static StoreDto from(Store store) {
            return new StoreDto(store.getId(), store.getName(), store.getAddress(), store.getPhone());
        }
    }

    @JacksonXmlRootElement(localName = "stores")
    public record StoresDto(
            @JacksonXmlElementWrapper(useWrapping = false)
            @JacksonXmlProperty(localName = "store") List<StoreDto> stores) {}

    @JacksonXmlRootElement(localName = "item")
    public record ItemDto(Long id, String name, String sku, String category) {
        public static ItemDto from(Item item) {
            return new ItemDto(item.getId(), item.getName(), item.getSku(), item.getCategory());
        }
    }

    @JacksonXmlRootElement(localName = "items")
    public record ItemsDto(
            @JacksonXmlElementWrapper(useWrapping = false)
            @JacksonXmlProperty(localName = "item") List<ItemDto> items) {}

    @JacksonXmlRootElement(localName = "entry")
    public record InventoryDto(Long id, Long storeId, String storeName, Long itemId, String itemName,
                               Integer quantity, BigDecimal unitPrice) {
        public static InventoryDto from(InventoryEntry entry) {
            return new InventoryDto(entry.getId(), entry.getStore().getId(), entry.getStore().getName(),
                    entry.getItem().getId(), entry.getItem().getName(), entry.getQuantity(), entry.getUnitPrice());
        }
    }

    @JacksonXmlRootElement(localName = "inventory")
    public record InventoryListDto(
            @JacksonXmlElementWrapper(useWrapping = false)
            @JacksonXmlProperty(localName = "entry") List<InventoryDto> entries) {}
}
