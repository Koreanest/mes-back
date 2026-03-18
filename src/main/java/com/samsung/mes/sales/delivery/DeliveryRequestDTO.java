package com.samsung.mes.sales.delivery;

import java.time.LocalDate;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryRequestDTO {
    private Long orderLineId;
    private Integer deliverQty;
    private LocalDate deliveryDate; // null이면 오늘로 처리
    private String warehouse;
    private String remark;
}
