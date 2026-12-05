package ru.aks.retail.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.aks.retail.model.OutboxMessage;

public interface OutboxRepository extends JpaRepository<OutboxMessage, Long> {
    List<OutboxMessage> findTop50ByOrderByIdAsc();
}
