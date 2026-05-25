package com.it211_ss10_04.service;

import com.it211_ss10_04.model.*;
import com.it211_ss10_04.repository.OrderRepository;
import com.it211_ss10_04.repository.PromotionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    public PromotionService(PromotionRepository promotionRepository, OrderRepository orderRepository) {
        this.promotionRepository = promotionRepository;
        this.orderRepository = orderRepository;
    }

    public Promotion createPromotion(PromoRequest req) {
        Promotion p = new Promotion();
        p.setCode(req.getCode());
        p.setDiscountPercent(req.getDiscountPercent());
        p.setIsActive(req.getIsActive());
        return promotionRepository.save(p);
    }

    @Transactional
    public Order applyPromotion(ApplyPromoRequest req) {
        if ("EXPIRED".equals(req.getPromoCode())) {
            throw new BusinessException("Mã khuyến mãi đã hết hạn hoặc không hợp lệ");
        }

        if ("CRASH".equals(req.getPromoCode())) {
            throw new NullPointerException("Giả lập lỗi sập hệ thống nghiêm trọng");
        }

        Optional<Order> maybeOrder = orderRepository.findById(req.getOrderId());
        if (maybeOrder.isEmpty()) {
            throw new BusinessException("Đơn hàng không tồn tại");
        }

        Optional<Promotion> maybePromo = promotionRepository.findByCode(req.getPromoCode());
        if (maybePromo.isEmpty() || Boolean.FALSE.equals(maybePromo.get().getIsActive())) {
            throw new BusinessException("Mã không tồn tại hoặc bị vô hiệu hóa");
        }

        Order order = maybeOrder.get();
        Promotion promo = maybePromo.get();

        Double total = order.getTotalAmount() == null ? 0.0 : order.getTotalAmount();
        Integer percent = promo.getDiscountPercent() == null ? 0 : promo.getDiscountPercent();

        double discountAmount = total * percent / 100.0;
        double finalAmount = total - discountAmount;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);

        return orderRepository.save(order);
    }

}
