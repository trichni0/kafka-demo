package org.example.consumer.controller;

import java.util.List;

import org.example.consumer.service.OrderAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderAuditService orderAuditService;

    @GetMapping("/processed")
    public List<String> getProcessedOrders() {
        return orderAuditService.getProcessedOrders();
    }

   
    @GetMapping("/status")
    public String getStatus() {

        int processedOrdersCount = orderAuditService.getProcessedOrdersCount();
        return "Consumer service is running.Processed orders: " + processedOrdersCount;
    }
    @GetMapping("/test")
    public String getTest() {

        return "testtttttttttttttttttttt";
    }
}
