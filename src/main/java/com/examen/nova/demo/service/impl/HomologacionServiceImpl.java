package com.examen.nova.demo.service.impl;

import com.examen.nova.demo.dto.CanonicalProductDto;
import com.examen.nova.demo.client.FakestoreapiResponse;
import com.examen.nova.demo.client.DummyjsonProductResponse;
import com.examen.nova.demo.client.ProviderClient;
import com.examen.nova.demo.service.HomologacionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
public class HomologacionServiceImpl implements HomologacionService {

    private static final Logger LOGGER = LoggerFactory.getLogger(HomologacionServiceImpl.class);

    private final ProviderClient providerClient;

    public HomologacionServiceImpl(ProviderClient inventoryProvidersClient) {
        this.providerClient = inventoryProvidersClient;
    }

    public List<CanonicalProductDto> getHomologatedProducts() {
        Stream<CanonicalProductDto> providerAProducts = providerClient.getProviderFakeProducts().stream()
                .map(this::toCanonicalFromFake);
        Stream<CanonicalProductDto> providerBProducts = providerClient.getProviderDummyProducts().stream()
                .map(this::toCanonicalFromDummy);

        return Stream.concat(providerAProducts, providerBProducts).toList();
    }

    private CanonicalProductDto toCanonicalFromFake(FakestoreapiResponse fakeResponse) {
        String externalId = fakeResponse.id() == null ? "UNKNOWN" : fakeResponse.id().toString();
        LOGGER.info("AUDITORIA: Fakestore product {} SIN stock. DefaulT stock ES 0.", externalId);

        Double normalizedRating = fakeResponse.rating() == null ? null : fakeResponse.rating().rate();
        return new CanonicalProductDto(
                "P1_" + externalId,
                externalId,
                fakeResponse.title(),
                fakeResponse.description(),
                fakeResponse.category(),
                fakeResponse.price(),
                normalizedRating,
                0,
                "Fakestore"
        );
    }

    private CanonicalProductDto toCanonicalFromDummy(DummyjsonProductResponse dummyResponse) {
        String externalId = dummyResponse.id() == null ? "UNKNOWN" : dummyResponse.id().toString();
        return new CanonicalProductDto(
                "P2_" + externalId,
                externalId,
                dummyResponse.title(),
                dummyResponse.description(),
                dummyResponse.category(),
                dummyResponse.price(),
                dummyResponse.rating(),
                dummyResponse.stock() == null ? 0 : dummyResponse.stock(),
                "Dummyjson"
        );
    }


}
