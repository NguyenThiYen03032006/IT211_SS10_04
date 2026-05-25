package com.it211_ss10_04.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplyPromoRequest {

    @NotNull
    private Long orderId;

    @NotNull
    private String promoCode;

}
