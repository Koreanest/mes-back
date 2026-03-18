package com.samsung.mes.sales.delivery;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;



public interface DeliveryRepository extends JpaRepository<Delivery, Long> {
    List<Delivery> findByOrderLineIdOrderByCreatedAtDesc(Long orderLineId);
}