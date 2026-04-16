package com.examen.nova.demo.api.dto;

import com.examen.nova.demo.dto.CanonicalProductDto;
import com.examen.nova.demo.service.HomologacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpResponse;
import java.util.List;

@RestController
@RequestMapping("/api/homologacion")
public class HomologacionApi {

    private final HomologacionService homologacionService;

    public HomologacionApi(HomologacionService homologacionService){
        this.homologacionService = homologacionService;
    }

    @GetMapping
    public ResponseEntity<List<CanonicalProductDto>> getHomologatedProducts() {

        return ResponseEntity.ok(homologacionService.getHomologatedProducts());
    }


}
