package com.sweetystore.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class SaleItemRequestDTO {

    @NotNull(message = "productId should not be null")
    @Positive(message = "Product ID must be greater than zero")
    private Long productId;

    @NotNull(message = "quantity should not be null")
    @Positive(message = "quantity should be at least 1")
    private Integer quantity;

}
