package ru.aks.retail.web;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import java.net.URI;
import java.util.Locale;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.aks.retail.model.Item;
import ru.aks.retail.model.Store;
import ru.aks.retail.service.RetailService;
import ru.aks.retail.web.ApiDtos.InventoryDto;
import ru.aks.retail.web.ApiDtos.InventoryListDto;
import ru.aks.retail.web.ApiDtos.ItemDto;
import ru.aks.retail.web.ApiDtos.ItemsDto;
import ru.aks.retail.web.ApiDtos.StoreDto;
import ru.aks.retail.web.ApiDtos.StoresDto;

@RestController
@RequestMapping("/api")
public class ApiController {
    private static final String XML_START = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
            + "<?xml-stylesheet type=\"text/xsl\" href=\"/retail.xsl\"?>\n";

    private final RetailService service;
    private final ObjectMapper jsonMapper;
    private final XmlMapper xmlMapper = new XmlMapper();

    public ApiController(RetailService service, ObjectMapper jsonMapper) {
        this.service = service;
        this.jsonMapper = jsonMapper;
    }

    @GetMapping("/stores")
    public ResponseEntity<String> stores(@RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        return reply(new StoresDto(service.stores().stream().map(StoreDto::from).toList()), accept, HttpStatus.OK, null);
    }

    @GetMapping("/stores/{id}")
    public ResponseEntity<String> store(@PathVariable Long id,
                                        @RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        return reply(StoreDto.from(service.store(id)), accept, HttpStatus.OK, null);
    }

    @PostMapping(path = "/stores", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<String> addStore(@RequestBody StoreDto data,
                                           @RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        Store saved = service.saveStore(storeFrom(data, null));
        return reply(StoreDto.from(saved), accept, HttpStatus.CREATED, "/api/stores/" + saved.getId());
    }

    @PutMapping(path = "/stores/{id}", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<String> updateStore(@PathVariable Long id, @RequestBody StoreDto data,
                                              @RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        return reply(StoreDto.from(service.saveStore(storeFrom(data, id))), accept, HttpStatus.OK, null);
    }

    @DeleteMapping("/stores/{id}")
    public ResponseEntity<Void> deleteStore(@PathVariable Long id) {
        service.deleteStore(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/items")
    public ResponseEntity<String> items(@RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        return reply(new ItemsDto(service.items().stream().map(ItemDto::from).toList()), accept, HttpStatus.OK, null);
    }

    @GetMapping("/items/{id}")
    public ResponseEntity<String> item(@PathVariable Long id,
                                       @RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        return reply(ItemDto.from(service.item(id)), accept, HttpStatus.OK, null);
    }

    @PostMapping(path = "/items", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<String> addItem(@RequestBody ItemDto data,
                                          @RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        Item saved = service.saveItem(itemFrom(data, null));
        return reply(ItemDto.from(saved), accept, HttpStatus.CREATED, "/api/items/" + saved.getId());
    }

    @PutMapping(path = "/items/{id}", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<String> updateItem(@PathVariable Long id, @RequestBody ItemDto data,
                                             @RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        return reply(ItemDto.from(service.saveItem(itemFrom(data, id))), accept, HttpStatus.OK, null);
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        service.deleteItem(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/inventory")
    public ResponseEntity<String> inventory(@RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        return reply(new InventoryListDto(service.inventory().stream().map(InventoryDto::from).toList()),
                accept, HttpStatus.OK, null);
    }

    @GetMapping("/inventory/{id}")
    public ResponseEntity<String> inventoryEntry(@PathVariable Long id,
                                                 @RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        return reply(InventoryDto.from(service.inventoryEntry(id)), accept, HttpStatus.OK, null);
    }

    @PostMapping(path = "/inventory", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<String> addInventory(@RequestBody InventoryForm data,
                                               @RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        data.setId(null);
        InventoryDto saved = InventoryDto.from(service.saveInventory(data));
        return reply(saved, accept, HttpStatus.CREATED, "/api/inventory/" + saved.id());
    }

    @PutMapping(path = "/inventory/{id}", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<String> updateInventory(@PathVariable Long id, @RequestBody InventoryForm data,
                                                  @RequestHeader(value = HttpHeaders.ACCEPT, required = false) String accept) {
        data.setId(id);
        return reply(InventoryDto.from(service.saveInventory(data)), accept, HttpStatus.OK, null);
    }

    @DeleteMapping("/inventory/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable Long id) {
        service.deleteInventory(id);
        return ResponseEntity.noContent().build();
    }

    private Store storeFrom(StoreDto data, Long id) {
        Store store = new Store();
        store.setId(id);
        store.setName(data.name());
        store.setAddress(data.address());
        store.setPhone(data.phone());
        return store;
    }

    private Item itemFrom(ItemDto data, Long id) {
        Item item = new Item();
        item.setId(id);
        item.setName(data.name());
        item.setSku(data.sku());
        item.setCategory(data.category());
        return item;
    }

    private ResponseEntity<String> reply(Object data, String accept, HttpStatus status, String location) {
        boolean xml = accept != null && accept.toLowerCase(Locale.ROOT).contains("xml");
        try {
            String body = xml ? XML_START + xmlMapper.writeValueAsString(data) : jsonMapper.writeValueAsString(data);
            ResponseEntity.BodyBuilder response = ResponseEntity.status(status)
                    .contentType(xml ? MediaType.APPLICATION_XML : MediaType.APPLICATION_JSON);
            if (location != null) response.location(URI.create(location));
            return response.body(body);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Cannot serialize response", e);
        }
    }
}
