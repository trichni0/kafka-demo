package org.example.consumer.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class OrderAuditService {
    
    private final List<String> processedOrders = new ArrayList<>();
    
    public void addProcessedOrder(String orderId) {
        processedOrders.add(orderId);
    }
    
    public List<String> getProcessedOrders() {
        return new ArrayList<>(processedOrders);
    }
    
    public int getProcessedOrdersCount() {
        return processedOrders.size();
    }
}
