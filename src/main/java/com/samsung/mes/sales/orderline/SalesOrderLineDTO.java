package com.samsung.mes.sales.orderline;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.*;

@Getter
@AllArgsConstructor
public class SalesOrderLineDTO {

    private Long id;
    private Long orderId;
    private String itemCode;
    private String itemName;
    private Long orderQty;
    private BigDecimal price;
    private BigDecimal amount;
    private Long deliveredQty;
    private Long remainQty;
    private LocalDate deliveryDate;
    private String spec;
}
