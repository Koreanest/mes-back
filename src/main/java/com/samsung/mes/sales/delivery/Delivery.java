package com.samsung.mes.sales.delivery;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "delivery")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // HeidiSQL 컬럼명이 order_line_id 라서 명시 매핑
    @Column(name = "order_line_id", nullable = false)
    private Long orderLineId;

    @Column(name = "deliver_qty", nullable = false)
    private Integer deliverQty;

    @Column(name = "delivery_date")
    private LocalDate deliveryDate;

    @Column(name = "warehouse")
    private String warehouse;

    @Column(name = "remark")
    private String remark;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void prePersist() {
        if (createdAt == null) createdAt = LocalDateTime.now();
        if (deliveryDate == null) deliveryDate = LocalDate.now();
    }
}
