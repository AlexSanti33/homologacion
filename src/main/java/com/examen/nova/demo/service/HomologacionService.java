package com.examen.nova.demo.service;

import com.examen.nova.demo.dto.CanonicalProductDto;

import java.util.List;

public interface HomologacionService {

    List<CanonicalProductDto> getHomologatedProducts();

}
