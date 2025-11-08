package com.recadinho.backend.Models;

import java.util.Map;

public record MPWebhookDTO(
    String type,
    String action,
    Map<String, String> data,
    String dateCreated,
    String id,
    boolean liveMode,
    String apiVersion,
    long userId
) {}
