package com.samsung.mes.inventory;


import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryItemResponse {
    private Long id;
private String itemCode, itemName, itemGroup, spec, warehouse, location, useYn, remark;
private Integer stockQty, safetyStock;
private BigDecimal inPrice, outPrice;
private LocalDateTime updatedAt;

}
