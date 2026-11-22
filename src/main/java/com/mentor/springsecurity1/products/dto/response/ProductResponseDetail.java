package com.mentor.springsecurity1.products.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ProductResponseDetail(String sku,
                                    String name,
                                    BigDecimal price,
                                    String status,
                                    String categoryName,
                                    @JsonProperty("category") Long categoryId,
                                    LocalDateTime createdAt
) {
}
