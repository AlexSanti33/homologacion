package com.examen.nova.demo.client;

import java.math.BigDecimal;

public record FakestoreapiResponse(Long id,
                                   String title,
                                   BigDecimal price,
                                   String description,
                                   String category,
                                   String image,
                                   ProviderARatingResponse rating){

    public record ProviderARatingResponse(
            Double rate,
            Integer count
    ) {
    }
}
