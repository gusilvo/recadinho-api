package com.recadinho.backend.Models.Constellation;

import java.time.LocalDateTime;
import java.util.List;

import com.recadinho.backend.Models.Order.Order;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "constellations")
public class Constellation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String owner;

    private List<String> messages;

    private LocalDateTime nextRequestMessageDate;

    private int releasedMessages;

    @Enumerated(EnumType.STRING)
    private ConstellationEnum type;

    private boolean finished = false;

    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;

    public Constellation() {
    }

    public Constellation(String owner, List<String> messages, LocalDateTime nextRequestMessageDate,
            ConstellationEnum type, Order order) {
        this.owner = owner;
        this.messages = messages;
        this.nextRequestMessageDate = nextRequestMessageDate;
        this.type = type;
        this.releasedMessages = 0;
        this.order = order;
    }

    public ConstellationDTO toDTO() {
        return new ConstellationDTO(owner, messages.subList(0, releasedMessages), nextRequestMessageDate, type, releasedMessages, finished);
    }

    public String getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public List<String> getMessages() {
        return messages;
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }

    public LocalDateTime getNextRequestMessageDate() {
        return nextRequestMessageDate;
    }

    public void setNextRequestMessageDate(LocalDateTime nextRequestMessageDate) {
        this.nextRequestMessageDate = nextRequestMessageDate;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getReleasedMessages() {
        return releasedMessages;
    }

    public void setReleasedMessages(int releasedMessages) {
        this.releasedMessages = releasedMessages;
    }

    public ConstellationEnum getType() {
        return type;
    }

    public void setType(ConstellationEnum type) {
        this.type = type;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

}
