package org.example.producer.controller;

import org.example.producer.model.Order;
import org.example.producer.service.OrderProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderProducer orderProducer;

    @PostMapping
    public String createOrder(@RequestBody Order order) {
        order.setId(UUID.randomUUID().toString());
        orderProducer.sendOrder(order);
        return "Commande envoyée avec succès: " + order.getId();
    }

    @GetMapping("/test")
    public Order testOrder() {
        Order testOrder = new Order();
        testOrder.setId(UUID.randomUUID().toString());
        testOrder.setProduct("Produit Test");
        testOrder.setQuantity(2);
        testOrder.setPrice(99.99);
        
        orderProducer.sendOrder(testOrder);
        return testOrder;
    }
}
