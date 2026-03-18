package com.samsung.mes.sales.delivery;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.*;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryResponseDTO {
    private Long id;
    private Long orderLineId;
    private Integer deliverQty;
    private LocalDate deliveryDate;
    private String warehouse;
    private String remark;
    private LocalDateTime createdAt;
}
