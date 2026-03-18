package com.samsung.mes.sales.orderline;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "sales_order_line")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalesOrderLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false)
    private Long orderId;   // SalesOrder와 나중에 연관관계로 바꿔도 됨

    @Column(name = "item_code", length = 30, nullable = false)
    private String itemCode;

    @Column(name = "item_name", length = 30, nullable = false)
    private String itemName;

    @Column(name = "order_qty", nullable = false)
    private Long orderQty;

    @Column(name = "price", precision = 18, scale = 2)
    private BigDecimal price;

    @Column(name = "amount", precision = 18, scale = 2)
    private BigDecimal amount;

    @Column(name = "delivered_qty")
    private Long deliveredQty;

    @Column(name = "remain_qty")
    private Long remainQty;

    @Column(name = "remark", length = 1000)
    private String remark;

    @Column(name = "delivery_date")
    private LocalDate deliveryDate;

    @Column(name = "spec", length = 30)
    private String spec;
}
