package com.it211_ss10_04.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PromoRequest {

    @NotBlank
    private String code;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    private Integer discountPercent;

    @NotNull
    private Boolean isActive;

}
