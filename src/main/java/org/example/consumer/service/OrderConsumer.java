package org.example.consumer.service;

import org.example.producer.model.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderConsumer.class);
    
    @Autowired
    private OrderAuditService orderAuditService;

    @KafkaListener(topics = "orders", groupId = "order-group")
    public void consumeOrder(Order order) {
        logger.info("Réception de la commande: {}", order);
        
        // Traitement de la commande
        processOrder(order);
    }

    private void processOrder(Order order) {
        logger.info("Traitement de la commande {} - Produit: {}, Quantité: {}, Prix: {}", 
                   order.getId(), order.getProduct(), order.getQuantity(), order.getPrice());
        
        // Simuler un traitement
        try {
            Thread.sleep(1000);
            logger.info("Commande {} traitée avec succès", order.getId());
            
            // Ajouter la commande traitée à l'audit
            orderAuditService.addProcessedOrder(order.getId());
        } catch (InterruptedException e) {
            logger.error("Erreur lors du traitement de la commande {}", order.getId(), e);
        }
    }
}
