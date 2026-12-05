package ru.aks.retail.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.jms.Topic;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.aks.retail.model.OutboxMessage;
import ru.aks.retail.repository.OutboxRepository;

@Component
public class ChangePublisher {
    private final JmsTemplate jmsTemplate;
    private final ObjectMapper mapper;
    private final Topic topic;
    private final OutboxRepository outbox;

    public ChangePublisher(JmsTemplate jmsTemplate, ObjectMapper mapper, Topic topic, OutboxRepository outbox) {
        this.jmsTemplate = jmsTemplate;
        this.mapper = mapper;
        this.topic = topic;
        this.outbox = outbox;
    }

    public void queue(String operation, String entityType, Long entityId, String details, Integer quantity) {
        try {
            String payload = mapper.writeValueAsString(
                    ChangeEvent.create(operation, entityType, entityId, details, quantity));
            outbox.save(new OutboxMessage(payload));
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Cannot serialize change event", e);
        }
    }

    @Scheduled(fixedDelay = 2000, initialDelay = 5000)
    public void sendPending() {
        for (OutboxMessage message : outbox.findTop50ByOrderByIdAsc()) {
            jmsTemplate.convertAndSend(topic, message.getPayload());
            outbox.deleteById(message.getId());
        }
    }
}
