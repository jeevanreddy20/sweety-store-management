package com.sweetystore.controller;

import com.sweetystore.dto.SaleRequestDTO;
import com.sweetystore.dto.SaleResponseDTO;
import com.sweetystore.entity.Sale;
import com.sweetystore.service.SaleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleService saleService;

    public SaleController(SaleService saleService) {
        this.saleService = saleService;
    }


    @PostMapping("/createsale")
    public ResponseEntity<SaleResponseDTO> sale(@Valid @RequestBody SaleRequestDTO request){
        SaleResponseDTO saleResponseDTO  = saleService.createSale(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saleResponseDTO);
    }
}
