package ru.aks.retail.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.activemq.artemis.jms.client.ActiveMQTopic;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Component
public class ChangePublisher {
    private final JmsTemplate jmsTemplate;
    private final ObjectMapper mapper;
    private final ActiveMQTopic topic = new ActiveMQTopic("retail.changes");

    public ChangePublisher(JmsTemplate jmsTemplate, ObjectMapper mapper) {
        this.jmsTemplate = jmsTemplate;
        this.mapper = mapper;
    }

    public void publishAfterCommit(String operation, String entityType, Long entityId,
                                   String details, Integer quantity) {
        if (!TransactionSynchronizationManager.isActualTransactionActive()) {
            throw new IllegalStateException("Change event requires a database transaction");
        }
        try {
            String payload = mapper.writeValueAsString(
                    ChangeEvent.create(operation, entityType, entityId, details, quantity));
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    jmsTemplate.convertAndSend(topic, payload);
                }
            });
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Cannot serialize change event", e);
        }
    }
}
