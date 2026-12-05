package ru.aks.retail.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.aks.retail.model.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
