package com.it211_ss10_04.repository;

import com.it211_ss10_04.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

}