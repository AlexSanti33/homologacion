package com.examen.nova.demo.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

@Component
public class ProviderClient {

    private static final String PROVIDER_FAKE_URL = "https://fakestoreapi.com/products";
    private static final String PROVIDER_DUMMY_URL = "https://dummyjson.com/products";

    private final RestClient restClient;

    public ProviderClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<FakestoreapiResponse> getProviderFakeProducts() {
        FakestoreapiResponse[] products = restClient.get()
                .uri(PROVIDER_FAKE_URL)
                .retrieve()
                .body(FakestoreapiResponse[].class);

        if (products == null) {
            return Collections.emptyList();
        }

        return Arrays.stream(products)
                .filter(Objects::nonNull)
                .toList();
    }

    public List<DummyjsonProductResponse> getProviderDummyProducts() {
        DummyjsonEnvelope envelope = restClient.get()
                .uri(PROVIDER_DUMMY_URL)
                .retrieve()
                .body(DummyjsonEnvelope.class);

        if (envelope == null || envelope.products() == null) {
            return Collections.emptyList();
        }

        return envelope.products().stream()
                .filter(Objects::nonNull)
                .toList();
    }

}
