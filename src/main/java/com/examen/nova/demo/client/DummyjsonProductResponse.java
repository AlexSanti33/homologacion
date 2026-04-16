package com.examen.nova.demo.client;

import java.math.BigDecimal;
import java.util.List;

public record DummyjsonProductResponse(	Long id,
                                           String title,
                                           String description,
                                           String category,
                                           BigDecimal price,
                                           Double rating,
                                           Integer stock) {

}
