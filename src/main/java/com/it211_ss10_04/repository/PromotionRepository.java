package com.it211_ss10_04.repository;

import java.util.Optional;

import com.it211_ss10_04.model.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    Optional<Promotion> findByCode(String code);

}
