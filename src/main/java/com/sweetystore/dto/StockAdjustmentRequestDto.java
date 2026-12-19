package com.sweetystore.dto;

import jakarta.validation.constraints.Positive;
import lombok.Data;
import jakarta.validation.constraints.NotNull;

@Data
public class StockAdjustmentRequestDto {
    @NotNull(message = "quantity should not be null")
    @Positive(message = "Stock adjustment quantity must be greater than zero")
    private Integer quantity;

}
