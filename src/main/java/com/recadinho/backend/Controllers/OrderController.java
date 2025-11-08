package com.recadinho.backend.Controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mercadopago.exceptions.MPApiException;
import com.mercadopago.exceptions.MPException;
import com.mercadopago.resources.preference.Preference;
import com.recadinho.backend.Models.Order.OrderDTO;
import com.recadinho.backend.Services.MercadoPagoService;

@RestController
@RequestMapping("api/order")
public class OrderController {
    
    private static final Logger logger = LoggerFactory.getLogger(MercadoPagoService.class);

    private MercadoPagoService mercadoPagoService;
    
    public OrderController(MercadoPagoService mercadoPagoService) {
        this.mercadoPagoService = mercadoPagoService;
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestBody OrderDTO orderDTO) {
        try {
            Preference preference = mercadoPagoService.criarPreferencia(orderDTO);

            Map<String, String> response = new HashMap<>();
            response.put("checkoutUrl", preference.getInitPoint());
            response.put("preferenceId", preference.getId());

            return ResponseEntity.ok(response);
        } catch (MPApiException e) {
            e.printStackTrace();
            logger.error("MercadoPago API error: {} - {}", e.getApiResponse().getContent(), e.getMessage());
            return ResponseEntity.badRequest().body("Erro ao criar o checkout");
        } catch (MPException e) {
            return ResponseEntity.badRequest().body("Erro ao criar o checkout");
        }
    }
}
