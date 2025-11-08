package com.recadinho.backend.Models.Constellation;

import java.time.LocalDateTime;
import java.util.List;

public class ConstellationDTO {
	
    private String owner;

    private List<String> messages;

    private LocalDateTime nextRequestMessageDate;

    private ConstellationShape shape;

    private boolean finished;

    public ConstellationDTO(String owner, List<String> messages, LocalDateTime nextRequestMessageDate,
            ConstellationEnum type, int releasedMessages, boolean finished) {
        this.owner = owner;
        this.messages = messages;
        this.nextRequestMessageDate = nextRequestMessageDate;
        this.shape = new ConstellationShape(type, releasedMessages);
        this.finished = finished;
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

    public ConstellationShape getShape() {
        return shape;
    }

    public void setShape(ConstellationShape shape) {
        this.shape = shape;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    
}
