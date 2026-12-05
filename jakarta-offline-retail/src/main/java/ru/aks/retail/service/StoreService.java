package ru.aks.retail.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import ru.aks.retail.model.Store;

@Stateless
public class StoreService {
    @PersistenceContext(unitName = "offlineRetailPU")
    private EntityManager entityManager;

    public List<Store> findAll() {
        return entityManager.createQuery("SELECT s FROM Store s ORDER BY s.name", Store.class).getResultList();
    }

    public Store save(Store store) {
        if (store.getId() == null) {
            entityManager.persist(store);
            return store;
        }
        return entityManager.merge(store);
    }

    public void delete(Long id) {
        Store store = entityManager.find(Store.class, id);
        if (store != null) entityManager.remove(store);
    }
}
