package com.recadinho.backend.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.recadinho.backend.Infra.MPValidator;
import com.recadinho.backend.Models.MPWebhookDTO;
import com.recadinho.backend.Models.MPaymentDTO;
import com.recadinho.backend.Services.MercadoPagoService;
import com.recadinho.backend.Services.WebhookService;


@RestController
@RequestMapping("/api/webhook")
public class WebhookController {

    private MercadoPagoService mercadoPagoService;

    private MPValidator mpValidator;

    private WebhookService webhookService;

    public WebhookController(MercadoPagoService mercadoPagoService, MPValidator mpValidator, WebhookService webhookService) {
        this.mercadoPagoService = mercadoPagoService;
        this.mpValidator = mpValidator;
        this.webhookService = webhookService;
    }

    @PostMapping("/mercadopago")
    public ResponseEntity<?> receberWebhook(@RequestHeader("x-request-id") String requestID,
            @RequestHeader("x-signature") String xSignature, @RequestBody MPWebhookDTO payload) {

        if (!mpValidator.validarPayload(xSignature, requestID, payload)) {
            return ResponseEntity.status(401).body("Assinatura inválida");
        }

        if ("payment".equals(payload.type()) && "payment.updated".equals(payload.action())) {

            MPaymentDTO payment = mercadoPagoService.getPaymentById(payload.data().get("id"));

            if ("approved".equals(payment.status())) {

                return webhookService.approveOrderAndCreateConstellation(payment);
            }
        }
            return ResponseEntity.ok().build();
    }
}
