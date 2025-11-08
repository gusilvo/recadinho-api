package com.recadinho.backend.Services;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.recadinho.backend.Models.MPaymentDTO;
import com.recadinho.backend.Models.Constellation.Constellation;
import com.recadinho.backend.Models.Order.Order;
import com.recadinho.backend.Repositories.OrderRepository;

import jakarta.mail.MessagingException;

@Service
public class WebhookService {

    private OrderRepository orderRepository;

    private EmailService emailService;

    private ConstellationService constellationService;

    public WebhookService(OrderRepository orderRepository, EmailService emailService, ConstellationService constellationService) {
        this.orderRepository = orderRepository;
        this.emailService = emailService;
        this.constellationService = constellationService;
    }
    
    public ResponseEntity<?> approveOrderAndCreateConstellation(MPaymentDTO payment) {
        Optional<Order> order = getOrder(payment);

        if (order.isEmpty()) {
            return ResponseEntity.status(400).body("O pedido não existe");
        }
        Order orderToUpdate = order.get();
        orderToUpdate.setPaymentStatus("approved");

        if (alreadyExistConstellation(orderToUpdate)) {
            return ResponseEntity.status(400).body("Constelação já criada");
        }

        Constellation constellation = constellationService.createConstellation(orderToUpdate);

        try {
            emailService.enviarEmailConfirmacaoCompra(constellation);
        } catch (MessagingException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Erro ao enviar o e-mail");
        }
        
        return ResponseEntity.status(201).build();
        }

    private boolean alreadyExistConstellation(Order orderToUpdate) {
        Optional<Constellation> existingConstellation = constellationService.findByOrder(orderToUpdate);
        if (existingConstellation.isPresent()) {
            return true;            
        }
        
        return false;
    }

    private Optional<Order> getOrder(MPaymentDTO payment) {
        String orderId = payment.external_reference();
        Optional<Order> order = orderRepository.findById(orderId);
        return order;
    }
}
