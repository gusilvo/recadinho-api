package com.recadinho.backend.Models.Order;

import java.util.List;

import com.recadinho.backend.Models.Constellation.ConstellationEnum;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    private String email;

    @Enumerated(EnumType.STRING)
    private ConstellationEnum type;

    private List<String> messages;

    private String owner;

    private String paymentStatus;

    private String paymentId;

    public Order() {}

    public Order(String email, ConstellationEnum type, List<String> messages, String owner, String paymentStatus, String paymentId) {
        this.email = email;
        this.type = type;
        this.messages = messages;
        this.owner = owner;
        this.paymentStatus = paymentStatus;
        this.paymentId = paymentId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ConstellationEnum getType() {
        return type;
    }

    public void setType(ConstellationEnum type) {
        this.type = type;
    }

    public List<String> getMessages() {
        return messages;
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

}
