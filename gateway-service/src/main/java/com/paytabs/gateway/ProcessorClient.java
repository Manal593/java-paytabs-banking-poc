
package com.paytabs.gateway;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class ProcessorClient {

    private final RestClient restClient;

    public ProcessorClient(
            @Value("${banking.processor.url}") String processorUrl) {

        this.restClient = RestClient.builder()
                .baseUrl(processorUrl)
                .build();
    }

    public Object processTransaction(Map<String, Object> request) {
        return restClient.post()
                .uri("/process")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(Object.class);
    }

    public Object getAllTransactions() {
        return restClient.get()
                .uri("/api/transactions")
                .retrieve()
                .body(Object.class);
    }

    public Object getBalance(String cardNumber) {
        return restClient.get()
                .uri("/api/balance/{cardNumber}", cardNumber)
                .retrieve()
                .body(Object.class);
    }

    public Object getCustomerTransactions(String cardNumber) {
        return restClient.get()
                .uri("/api/transactions/{cardNumber}", cardNumber)
                .retrieve()
                .body(Object.class);
    }
}
