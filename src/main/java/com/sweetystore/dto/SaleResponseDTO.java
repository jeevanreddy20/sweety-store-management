package com.sweetystore.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class SaleResponseDTO {
    private Long id;
    private String customerName;
    private LocalDateTime saleDate;
    private BigDecimal totalAmount;

}
