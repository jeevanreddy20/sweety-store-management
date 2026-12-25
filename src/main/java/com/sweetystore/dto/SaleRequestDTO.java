package com.sweetystore.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class SaleRequestDTO {

    @NotBlank(message = "Customer name is required")
    private String customerName;

    @NotEmpty(message = "At least one item is required")
    @Valid
    private List<@NotNull SaleItemRequestDTO> items;

}
