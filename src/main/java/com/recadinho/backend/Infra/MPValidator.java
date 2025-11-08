package com.recadinho.backend.Infra;

import org.apache.commons.codec.digest.HmacUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.recadinho.backend.Models.MPWebhookDTO;

@Component
public class MPValidator {
    @Value("${mercadopago.notification.secret}")
    private String secret;
    public boolean validarPayload(String xSignature, String requestId, MPWebhookDTO payload) {
        String[] signatureParts = xSignature.split(",");
        String tsHeader = signatureParts[0].split("=")[1];
        String v1Signature = signatureParts[1].split("=")[1];

        String signedTemplate = "id:" + payload.data().get("id") + ";request-id:" + requestId + ";ts:" + tsHeader + ";";

        String cyphedSignature = new HmacUtils("HmacSHA256", secret).hmacHex(signedTemplate);

        return cyphedSignature.equals(v1Signature);
    }
}
