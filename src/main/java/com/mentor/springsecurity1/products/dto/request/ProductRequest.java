package com.mentor.springsecurity1.products.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {

    @NotBlank @Size(max = 50) String sku;

    @NotBlank @Size(max = 50) String name;

    @NotNull @DecimalMin("0.00") @Digits(integer = 10, fraction = 2) BigDecimal price;

    @NotNull @PositiveOrZero Integer stock;

    @Pattern(regexp = "^(ACTIVE|INACTIVE)$")
    String status;

    @NotNull Long categoryId;


}


