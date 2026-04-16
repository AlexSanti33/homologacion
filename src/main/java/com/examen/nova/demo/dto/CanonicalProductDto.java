package com.examen.nova.demo.dto;

import java.math.BigDecimal;

public record CanonicalProductDto(String internalId,
                                  String externalId,
                                  String title,
                                  String description,
                                  String category,
                                  BigDecimal price,
                                  Double rating,
                                  Integer stock,
                                  String provider) {
}
