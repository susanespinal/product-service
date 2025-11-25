package dev.sespinal.productservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record ProductRequest(
    @NotBlank
    @Size(max = 120)
    String name,

    @NotBlank
    @Size(max = 255)
    String description,

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    BigDecimal price,

    @NotNull
    @PositiveOrZero
    Integer stock,

    @NotNull
    Long categoryId
) {

}
