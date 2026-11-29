package ru.aks.retail.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.aks.retail.model.InventoryEntry;
import ru.aks.retail.model.Item;
import ru.aks.retail.model.Store;
import ru.aks.retail.service.RetailService;

@Controller
public class RetailController {
    private final RetailService service;

    public RetailController(RetailService service) { this.service = service; }

    @GetMapping("/")
    public String index(@RequestParam(required = false) Long editStore,
                        @RequestParam(required = false) Long editItem,
                        @RequestParam(required = false) Long editInventory,
                        Model model) {
        model.addAttribute("stores", service.stores());
        model.addAttribute("items", service.items());
        model.addAttribute("inventory", service.inventory());
        model.addAttribute("storeForm", editStore == null ? new Store() : service.store(editStore));
        model.addAttribute("itemForm", editItem == null ? new Item() : service.item(editItem));
        InventoryForm form = new InventoryForm();
        if (editInventory != null) {
            InventoryEntry entry = service.inventoryEntry(editInventory);
            form.setId(entry.getId());
            form.setStoreId(entry.getStore().getId());
            form.setItemId(entry.getItem().getId());
            form.setQuantity(entry.getQuantity());
            form.setUnitPrice(entry.getUnitPrice());
        }
        model.addAttribute("inventoryForm", form);
        return "index";
    }

    @PostMapping("/stores/save")
    public String saveStore(@ModelAttribute Store store) {
        service.saveStore(store);
        return "redirect:/";
    }

    @PostMapping("/stores/delete/{id}")
    public String deleteStore(@PathVariable Long id) {
        service.deleteStore(id);
        return "redirect:/";
    }

    @PostMapping("/items/save")
    public String saveItem(@ModelAttribute Item item) {
        service.saveItem(item);
        return "redirect:/";
    }

    @PostMapping("/items/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        service.deleteItem(id);
        return "redirect:/";
    }

    @PostMapping("/inventory/save")
    public String saveInventory(@ModelAttribute InventoryForm form) {
        service.saveInventory(form);
        return "redirect:/";
    }

    @PostMapping("/inventory/delete/{id}")
    public String deleteInventory(@PathVariable Long id) {
        service.deleteInventory(id);
        return "redirect:/";
    }
}
