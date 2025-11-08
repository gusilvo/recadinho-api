package com.recadinho.backend.Services;

import com.mercadopago.MercadoPagoConfig;
import com.mercadopago.client.preference.PreferenceClient;
import com.mercadopago.client.preference.PreferenceRequest;
import com.mercadopago.client.preference.PreferenceItemRequest;
import com.mercadopago.client.preference.PreferenceBackUrlsRequest;
import com.mercadopago.exceptions.MPApiException;
import com.mercadopago.exceptions.MPException;
import com.mercadopago.resources.preference.Preference;
import com.recadinho.backend.Models.ConstellationProduct;
import com.recadinho.backend.Models.MPaymentDTO;
import com.recadinho.backend.Models.Order.Order;
import com.recadinho.backend.Models.Order.OrderDTO;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MercadoPagoService {

    @Value("${mercadopago.access.token}")
    private String mercadoPagoAccessToken;
    
    @Value("${frontend.url}")
    private String frontendUrl;

    @Value("${backend.url}")
    private String appBaseUrl;
    
    private Map<String, ConstellationProduct> constelacoes;

    private OrderService orderService;

    private static final String BASE_URL = "https://api.mercadopago.com/v1/payments/";

    private final RestTemplate restTemplate = new RestTemplate();


    public MercadoPagoService(OrderService orderService) {
        this.orderService = orderService;
    }
    
    @PostConstruct
    public void init() {
        MercadoPagoConfig.setAccessToken(mercadoPagoAccessToken);
        
        constelacoes = new HashMap<>();
        
        ConstellationProduct coracao = new ConstellationProduct();
        coracao.setName("Constelação de Coração");
        coracao.setPrice(new BigDecimal("9.90"));
        coracao.setDescription("Constelação de Coração com 10 estrelas");
        constelacoes.put("heart", coracao);
        
        ConstellationProduct teAmo = new ConstellationProduct();
        teAmo.setName("Constelação Te Amo");
        teAmo.setPrice(new BigDecimal("14.90"));
        teAmo.setDescription("Constelação Te Amo com 24 estrelas");
        constelacoes.put("teamo", teAmo);
        
        ConstellationProduct coracaoCupido = new ConstellationProduct();
        coracaoCupido.setName("Constelação Coração Cupido");
        coracaoCupido.setPrice(new BigDecimal("19.90"));
        coracaoCupido.setDescription("Constelação de Coração com flecha de cupido (22 estrelas)");
        constelacoes.put("cupidheart", coracaoCupido);
        
        ConstellationProduct gato = new ConstellationProduct();
        gato.setName("Constelação Gato");
        gato.setPrice(new BigDecimal("29.90"));
        gato.setDescription("Constelação Gato com 35 estrelas");
        constelacoes.put("cat", gato);
    }
    
    public Preference criarPreferencia(OrderDTO pedido) throws MPException, MPApiException {
        ConstellationProduct constelacao = constelacoes.get(pedido.getSelectedPlan().getName());
        if (constelacao == null) {
            throw new IllegalArgumentException("Tipo de constelação inválido");
        }
        
        PreferenceItemRequest itemRequest = PreferenceItemRequest.builder()
                .title(constelacao.getName())
                .description(constelacao.getDescription())
                .quantity(1)
                .currencyId("BRL")
                .unitPrice(constelacao.getPrice())
                .build();
        
        List<PreferenceItemRequest> items = new ArrayList<>();
        items.add(itemRequest);
        
        PreferenceBackUrlsRequest backUrls = PreferenceBackUrlsRequest.builder()
                .success(frontendUrl + "/pagamento/sucesso")
                .pending(frontendUrl + "/pagamento/pendente")
                .failure(frontendUrl + "/pagamento/falha")
                .build();
                
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("email", pedido.getEmail());
        metadata.put("tipoConstelacao", pedido.getSelectedPlan());
        metadata.put("nomeDestinatario", pedido.getRecipientName());

        Order order = orderService.saveOrder(pedido);

        PreferenceRequest preferenceRequest = PreferenceRequest.builder()
                .items(items)
                .backUrls(backUrls)
                .metadata(metadata)
                .externalReference(order.getId())
                .build();
        
        PreferenceClient client = new PreferenceClient();
        return client.create(preferenceRequest);
    }

    public MPaymentDTO getPaymentById(String paymentId) {
        String url = BASE_URL + paymentId;

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(mercadoPagoAccessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Void> entity = new HttpEntity<>(headers);
        HttpEntity<MPaymentDTO> response = restTemplate.exchange(url, HttpMethod.GET, entity, MPaymentDTO.class);

        if (response.getBody() != null) {
            return response.getBody();
        } else {
            throw new RuntimeException("Erro ao obter o pagamento");
        }
    }
}
