package com.samsung.mes.sales.orderline;



import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SalesOrderLineResponse {

    private Long id;
    private Long orderId;

    private String itemCode;
    private String itemName;
    private String spec;

    private Long orderQty;
    private BigDecimal price;
    private BigDecimal amount;

    private Long deliveredQty;
    private Long remainQty;

    private LocalDate deliveryDate;
    private String remark;
}

