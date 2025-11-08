package com.recadinho.backend.Models.Order;

import java.util.List;

import com.recadinho.backend.Models.Constellation.ConstellationEnum;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class OrderDTO {
    
    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email deve ser válido")
    private String email;

    @NotNull(message = "Tipo da constelação é obrigatório")
    private ConstellationEnum selectedPlan;

    @NotEmpty(message = "Mensagens são obrigatórias")
    @Size(min = 10, max = 35)
    private List<@NotBlank @Size(max = 255, message = "Mensagem deve ter no máximo 255 caracteres") String> messages;

    @NotBlank(message = "Nome do dono é obrigatório")
    @Size(max = 100, message = "Nome do dono deve ter no máximo 100 caracteres")
    private String recipientName;

    public OrderDTO() {}

    public OrderDTO(String email, ConstellationEnum selectedPlan, List<String> messages, String recipientName) {
        this.email = email;
        this.selectedPlan = selectedPlan;
        this.messages = messages;
        this.recipientName = recipientName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ConstellationEnum getSelectedPlan() {
        return selectedPlan;
    }

    public void setSelectedPlan(ConstellationEnum selectedPlan) {
        this.selectedPlan = selectedPlan;
    }

    public List<String> getMessages() {
        return messages;
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }
}