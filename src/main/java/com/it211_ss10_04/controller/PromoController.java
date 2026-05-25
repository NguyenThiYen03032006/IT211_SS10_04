package com.it211_ss10_04.controller;

import com.it211_ss10_04.model.ApplyPromoRequest;
import com.it211_ss10_04.model.Order;
import com.it211_ss10_04.model.PromoRequest;
import com.it211_ss10_04.model.Promotion;
import com.it211_ss10_04.service.PromotionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/promo")
public class PromoController {

    private final PromotionService promotionService;

    public PromoController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @PostMapping
    public ResponseEntity<Promotion> createPromotion(@Valid @RequestBody PromoRequest req) {
        Promotion saved = promotionService.createPromotion(req);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/apply")
    public ResponseEntity<Order> applyPromotion(@RequestBody ApplyPromoRequest req) {
        Order updated = promotionService.applyPromotion(req);
        return ResponseEntity.ok(updated);
    }

}
