package ru.aks.retail.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.aks.retail.model.ChangeLog;

public interface ChangeLogRepository extends JpaRepository<ChangeLog, Long> {
    boolean existsByEventId(UUID eventId);
}
