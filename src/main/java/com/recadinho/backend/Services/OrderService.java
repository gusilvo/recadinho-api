package com.recadinho.backend.Services;

import org.springframework.stereotype.Service;

import com.recadinho.backend.Models.Order.Order;
import com.recadinho.backend.Models.Order.OrderDTO;
import com.recadinho.backend.Repositories.OrderRepository;

@Service
public class OrderService {
    
    private OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order saveOrder(OrderDTO orderDTO) {
        Order order = new Order();
        order.setOwner(orderDTO.getRecipientName());
        order.setEmail(orderDTO.getEmail());
        order.setMessages(orderDTO.getMessages());
        order.setType(orderDTO.getSelectedPlan());
        order.setOwner(orderDTO.getRecipientName());
        order.setPaymentStatus("pending");
        
        return orderRepository.save(order);
    }
}
