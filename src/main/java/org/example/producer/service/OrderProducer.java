package org.example.producer.service;

import org.example.producer.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderProducer.class);
    private static final String TOPIC = "orders";
    
    @Autowired
    private KafkaTemplate<String, Order> kafkaTemplate;

    public void sendOrder(Order order) {
        logger.info("Envoi de la commande: {}", order);
        
        Message<Order> message = MessageBuilder
                .withPayload(order)
                .setHeader(KafkaHeaders.TOPIC, TOPIC)
                .setHeader(KafkaHeaders.MESSAGE_KEY, order.getId())
                .build();
        
        kafkaTemplate.send(message).addCallback(
            result -> logger.info("Message envoyé avec succès à Kafka - Offset: {}", 
                result.getRecordMetadata().offset()),
            ex -> logger.error("Erreur lors de l'envoi du message: {}", ex.getMessage(), ex)
        );
    }
}
