package ru.aks.retail.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import ru.aks.retail.model.Item;

@Stateless
public class ItemService {
    @PersistenceContext(unitName = "offlineRetailPU")
    private EntityManager entityManager;

    public List<Item> findAll() {
        return entityManager.createQuery("SELECT i FROM Item i ORDER BY i.name", Item.class).getResultList();
    }

    public Item save(Item item) {
        if (item.getId() == null) {
            entityManager.persist(item);
            return item;
        }
        return entityManager.merge(item);
    }

    public void delete(Long id) {
        Item item = entityManager.find(Item.class, id);
        if (item != null) entityManager.remove(item);
    }
}
