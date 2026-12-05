package ru.aks.retail.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

public record ChangeEvent(UUID eventId, String operation, String entityType, Long entityId,
                          String details, Integer quantity, String occurredAt) {
    public static ChangeEvent create(String operation, String entityType, Long entityId,
                                     String details, Integer quantity) {
        return new ChangeEvent(UUID.randomUUID(), operation, entityType, entityId,
                details, quantity, OffsetDateTime.now().toString());
    }

    public static ChangeEvent parse(ObjectMapper mapper, String text) {
        try {
            ChangeEvent event = mapper.readValue(text, ChangeEvent.class);
            if (event.eventId() == null || event.entityId() == null || event.entityId() <= 0
                    || event.operation() == null || event.entityType() == null
                    || !Set.of("INSERT", "UPDATE", "DELETE").contains(event.operation())
                    || !Set.of("Store", "Item", "InventoryEntry").contains(event.entityType())
                    || event.details() == null || event.details().isBlank() || event.occurredAt() == null
                    || (event.quantity() != null && event.quantity() < 0)
                    || ("InventoryEntry".equals(event.entityType()) && !"DELETE".equals(event.operation())
                            && event.quantity() == null)) {
                throw new IllegalArgumentException("Invalid change event");
            }
            OffsetDateTime.parse(event.occurredAt());
            return event;
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Invalid change message", e);
        }
    }
}
