package ru.aks.retail.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.TextMessage;
import java.time.OffsetDateTime;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.aks.retail.model.ChangeLog;
import ru.aks.retail.repository.ChangeLogRepository;

@Component
public class AuditListener {
    private final ObjectMapper mapper;
    private final ChangeLogRepository repository;

    public AuditListener(ObjectMapper mapper, ChangeLogRepository repository) {
        this.mapper = mapper;
        this.repository = repository;
    }

    @JmsListener(destination = "retail.changes", containerFactory = "topicListenerFactory")
    @Transactional
    public void onChange(Message message) throws JMSException {
        if (!(message instanceof TextMessage text)) throw new IllegalArgumentException("Expected TextMessage");
        ChangeEvent event = ChangeEvent.parse(mapper, text.getText());
        if (repository.existsByEventId(event.eventId())) return;
        ChangeLog log = new ChangeLog();
        log.setEventId(event.eventId());
        log.setOperation(event.operation());
        log.setEntityType(event.entityType());
        log.setEntityId(event.entityId());
        log.setDetails(event.details());
        log.setOccurredAt(OffsetDateTime.parse(event.occurredAt()));
        repository.save(log);
    }
}
