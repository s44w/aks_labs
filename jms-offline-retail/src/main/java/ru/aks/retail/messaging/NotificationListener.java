package ru.aks.retail.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.TextMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "spring.mail.password")
public class NotificationListener {
    private final ObjectMapper mapper;
    private final JavaMailSender mailSender;
    private final String from;
    private final String to;

    public NotificationListener(ObjectMapper mapper, JavaMailSender mailSender,
                                @Value("${spring.mail.username:}") String from,
                                @Value("${lab.mail.to:}") String to) {
        this.mapper = mapper;
        this.mailSender = mailSender;
        this.from = from;
        this.to = to;
    }

    @JmsListener(destination = "retail.changes", containerFactory = "topicListenerFactory")
    public void onChange(Message message) throws JMSException {
        if (!(message instanceof TextMessage text)) throw new IllegalArgumentException("Expected TextMessage");
        ChangeEvent event = ChangeEvent.parse(mapper, text.getText());
        if (!"InventoryEntry".equals(event.entityType()) || "DELETE".equals(event.operation())
                || event.quantity() > 3) return;
        if (from.isBlank() || to.isBlank()) throw new IllegalStateException("Mail addresses are not configured");
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setFrom(from);
        mail.setTo(to);
        mail.setSubject("Низкий остаток товара");
        mail.setText("Изменение остатка #" + event.entityId() + ": " + event.details());
        mailSender.send(mail);
    }
}
