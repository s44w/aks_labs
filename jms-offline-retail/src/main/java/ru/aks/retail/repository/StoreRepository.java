package ru.aks.retail.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.aks.retail.model.Store;

public interface StoreRepository extends JpaRepository<Store, Long> {
}
